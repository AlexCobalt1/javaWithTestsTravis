package com.example.javamavenjunithelloworld;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/* Intentionally demonstrates reversed expected/actual assertion arguments. */
public class JavaStyleIssueFixtureTest {

    @Test
    public void expectedAndActualAreReversed() {
        int actualLength = JavaStyleIssueFixture.cStyleArrayLength();
        assertEquals(actualLength, 4);
    }
}
