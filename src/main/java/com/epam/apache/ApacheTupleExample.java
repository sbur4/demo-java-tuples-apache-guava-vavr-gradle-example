package com.epam.apache;

import com.epam.model.User;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;

public class ApacheTupleExample {

    public static void main(String[] args) {
        simplePair();
        simpleTriple();
        simpleObjects();
    }

    private static void simpleObjects() {
        Triple<Integer, String, User> user = Triple.of(5, "John", new User(5, "John"));
        System.out.println("Name: " + user.getLeft() + ", Age: " + user.getMiddle() + ", User: " + user.getRight());
    }

    private static void simpleTriple() {
        Triple<String, Integer, String> user = Triple.of("John", 17, "Computer Science");
        System.out.println("Name: " + user.getLeft() + ", Age: " + user.getMiddle() + ", Major: " + user.getRight());
    }

    private static void simplePair() {
        Pair<String, Integer> user = Pair.of("John", 37);
        System.out.println("Name: " + user.getLeft() + ", Age: " + user.getRight());
    }
}
