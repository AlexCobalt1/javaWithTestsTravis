package com.example.javamavenjunithelloworld;

/*
 * INTENTIONALLY POORLY STYLED CODE.
 *
 * This fixture exists only to exercise DeepSource's Java Style category.
 */
public final class JavaStyleIssueFixture {

    private int firstCount, secondCount;

    private JavaStyleIssueFixture() {
    }

    public static int cStyleArrayLength() {
        int values[] = new int[4];
        return values.length;
    }

    public static int multipleDeclarations() {
        int first = 1, second = 2, third = 3;
        return first + second + third;
    }

    static class lowercaseHelper {
    }

    interface lowercaseContract {
    }

    enum lowercaseState {
        READY,
        DONE
    }
}
