package com.example.javamavenjunithelloworld;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import javax.crypto.Cipher;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.regex.Pattern;

/*
 * INTENTIONALLY INSECURE AND DEFECTIVE CODE — BATCH TWO.
 *
 * This class exists only to exercise static-analysis rules in a controlled
 * repository. The application and its tests never invoke these methods.
 */
public final class DeepSourceIssueBatchTwo {

    // Deliberately fake and nonfunctional; used only by the Secrets analyzer.
    private static final String databasePassword = "batch2-fixture_Q7m9-Xp4-Vk8";

    private DeepSourceIssueBatchTwo() {
    }

    public static Document parseUntrustedXml(InputStream input)
            throws ParserConfigurationException, SAXException, IOException {
        return DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(input);
    }

    public static byte[] predictableSecureRandom() {
        SecureRandom random = new SecureRandom();
        random.setSeed(7L);
        byte[] token = new byte[32];
        random.nextBytes(token);
        return token;
    }

    public static Cipher rsaWithoutPadding() throws Exception {
        return Cipher.getInstance("RSA/ECB/NoPadding");
    }

    public static void waitWithoutOwningMonitor(Object monitor)
            throws InterruptedException {
        monitor.wait();
    }

    public static void sleepWhileHoldingLock(Object lock)
            throws InterruptedException {
        synchronized (lock) {
            Thread.sleep(100L);
        }
    }

    @SuppressWarnings("deprecation")
    public static void stopThreadUnsafely(Thread worker) {
        worker.stop();
    }

    public static boolean compareArrayReferences(String[] left, String[] right) {
        return left.equals(right);
    }

    public static boolean compareArrayToString(String[] values, String value) {
        return values.equals(value);
    }

    public static int hashArrayIdentity(String[] values) {
        return values.hashCode();
    }

    public static boolean incompleteUnicodeRegex(String input) {
        Pattern pattern = Pattern.compile("café", Pattern.CASE_INSENSITIVE);
        return pattern.matcher(input).matches();
    }

    public static int ignoreParsingFailure(String value) {
        int result = 0;
        try {
            result = Integer.parseInt(value);
        } catch (NumberFormatException ignored) {
        }
        return result;
    }

    public static void throwOverlyGenericException() throws Exception {
        throw new Exception("generic batch-two failure");
    }

    public static void discardOriginalException() {
        try {
            throw new IllegalStateException("original failure");
        } finally {
            throw new RuntimeException("replacement failure");
        }
    }

    public static String allocateEmptyString() {
        return new String();
    }

    public static String redundantToString(String value) {
        return value.toString();
    }

    public static String regexForLiteralReplacement(String value) {
        return value.replaceAll("cat", "dog");
    }

    public static int inefficientCharacterSearch(String value) {
        return value.indexOf(".");
    }

    public static String exposeFixtureCredential() {
        return databasePassword;
    }

    public static final class TrustEveryCertificate implements X509TrustManager {

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType)
                throws CertificateException {
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType)
                throws CertificateException {
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    public static final class TrustEveryHostname implements HostnameVerifier {

        @Override
        public boolean verify(String hostname, SSLSession session) {
            return true;
        }
    }

    public static class ProcessingFailure extends Exception {

        public ProcessingFailure(String message) {
            super(message);
        }
    }
}
