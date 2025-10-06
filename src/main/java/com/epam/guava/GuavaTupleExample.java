package com.epam.guava;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;

public class GuavaTupleExample {

    public static void main(String[] args) {
        simpleTable();
    }

    private static void simpleTable() {
        Table<String, String, Integer> table = HashBasedTable.create();
        table.put("Math", "Alice", 85);
        System.out.println(table);
    }
}
