package com.epam.vavr;

import com.epam.model.User;
import io.vavr.Tuple;
import io.vavr.Tuple2;
import io.vavr.control.Try;
import io.vavr.control.Validation;

public class VavrTupleExample {

    public static void main(String[] args) {
        simplePair();
        simpleTry();
        simpleValidation();
    }

    private static void simplePair() {
        // from 0 to 8
        Tuple2<String, Integer> user = Tuple.of("Name", 1);
        System.out.println(user);
    }

    //
    private static void simpleTry() {
        // A successful computation
        Try<Integer> success = Try.of(() -> 10 / 2);
        System.out.println(success.get()); // Output: 5

        // A failed computation (division by zero)
        Try<Integer> failure = Try.of(() -> 10 / 0);
        System.out.println(failure.isFailure()); // Output: true

        // Recover from failure (fallback value)
        System.out.println(failure.getOrElse(0)); // Output: 0

        // Handle exception
        failure.onFailure(ex -> System.out.println("Error: " + ex.getMessage()));

        // Successful computation with better handling
        Try<Integer> success2 = Try.of(() -> 10 / 2)
                .onSuccess(result -> System.out.println("Division successful: " + result))
                .onFailure(error -> System.out.println("This won't be called"));
        System.out.println("Success result: " + success.get());

        // Failed computation with comprehensive error handling
        Try<Integer> failure2 = Try.of(() -> 10 / 0)
                .onSuccess(result -> System.out.println("This won't be called"))
                .onFailure(error -> System.out.println("Division failed: " + error.getMessage()));

        System.out.println("Is failure: " + failure.isFailure());
    }

    //

    private static void simpleValidation() {
        // Validate a valid user
        Validation<String, User> validUser = validateUser("John", 25);
        System.out.println(validUser); // Output: Valid(User{name='John', age=25})

        // Validate an invalid user
        Validation<String, User> invalidUser = validateUser("", -1);
        System.out.println(invalidUser); // Output: Invalid([Name is empty, Age must be greater than 0])
    }

    private static Validation<String, User> validateUser(String name, long age) {
        return Validation.combine(validateAge(age), validateName(name))
                .ap(User::new)
                .mapError(seq -> String.join(", ", seq));
    }

    private static Validation<String, String> validateName(String name) {
        return name == null || name.isEmpty()
                ? Validation.invalid("Name is empty")
                : Validation.valid(name);
    }

    private static Validation<String, Long> validateAge(long age) {
        return age <= 0
                ? Validation.invalid("Age must be greater than 0")
                : Validation.valid(age);
    }
}