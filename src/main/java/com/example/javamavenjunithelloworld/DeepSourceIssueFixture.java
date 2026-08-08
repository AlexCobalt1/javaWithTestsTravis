package com.example.javamavenjunithelloworld;

import javax.crypto.Cipher;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

/*
 * INTENTIONALLY INSECURE AND DEFECTIVE CODE.
 *
 * This class is a static-analysis fixture. The application never calls it.
 * Every method demonstrates one or more findings that DeepSource can report.
 * Do not copy this code into a production application.
 */
public final class DeepSourceIssueFixture {

    // Deliberately fake: tests the Secrets analyzer without exposing a credential.
    private static final String testPassword = "fixture-A7q9_Lm2-Kx4";

    private DeepSourceIssueFixture() {
    }

    public static boolean badNullCheck(String input) {
        return input != null || input.length() > 3;
    }

    public static int possibleNullDereference(boolean failBeforeAssignment) {
        String value = null;
        try {
            if (failBeforeAssignment) {
                throw new IllegalStateException("fixture");
            }
            value = "ready";
        } catch (IllegalStateException ignored) {
            // Intentionally swallowed, leaving value null.
        }
        return value.length();
    }

    public static boolean comparesStringsByIdentity(String role) {
        return role == "administrator";
    }

    public static boolean impossibleNaNComparison(double value) {
        return value == Double.NaN;
    }

    public static void endlessLoop() {
        while (true) {
            System.out.print("");
        }
    }

    public static void uselessControlFlow(int count) {
        if (count > 0) {
            // Intentionally empty.
        }
        for (int i = 0; i < count; i++) {
            // Intentionally empty.
        }
    }

    public static int overlyComplexMethod(int value) {
        int score = 0;
        if (value > 0) score++;
        if (value > 1) score++;
        if (value > 2) score++;
        if (value > 3) score++;
        if (value > 4) score++;
        if (value > 5) score++;
        if (value > 6) score++;
        if (value > 7) score++;
        if (value > 8) score++;
        if (value > 9) score++;
        if (value > 10) score++;
        if (value > 11) score++;
        if (value > 12) score++;
        if (value > 13) score++;
        if (value > 14) score++;
        if (value > 15) score++;
        return score;
    }

    public static void forceGarbageCollection() {
        System.gc();
    }

    public static String concatenateInLoop(List<String> values) {
        String result = "";
        for (String value : values) {
            result += value;
        }
        return result;
    }

    public static void prepareStatementInsideLoop(Connection connection, int count)
            throws SQLException {
        for (int i = 0; i < count; i++) {
            PreparedStatement statement = connection.prepareStatement(
                    "SELECT name FROM users WHERE id = ?");
            statement.setInt(1, i);
            statement.execute();
            statement.close();
        }
    }

    public static byte[] weakPasswordHash(String password) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("MD5");
        return digest.digest(password.getBytes(StandardCharsets.UTF_8));
    }

    public static Cipher weakEncryption() throws Exception {
        return Cipher.getInstance("DES/ECB/PKCS5Padding");
    }

    public static ResultSet sqlInjection(Statement statement, String userName)
            throws SQLException {
        return statement.executeQuery(
                "SELECT * FROM users WHERE name = '" + userName + "'");
    }

    public static Process commandInjectionFromSocket(Socket socket) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        String command = reader.readLine();
        return Runtime.getRuntime().exec(command);
    }

    public static byte[] pathTraversalFromSocket(Socket socket) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        String requestedFile = reader.readLine();
        return Files.readAllBytes(Paths.get("/srv/uploads/" + requestedFile));
    }

    public static int leakedFileDescriptor(String fileName) throws IOException {
        FileInputStream stream = new FileInputStream(fileName);
        return stream.read();
    }

    public static int overwrittenValue() {
        int value = 41;
        value = 42;
        return value;
    }

    public static void callsRunInsteadOfStart() {
        Thread worker = new Thread(() -> System.out.println(testPassword));
        worker.run();
    }
}
