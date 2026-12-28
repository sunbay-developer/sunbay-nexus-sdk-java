package com.sunmi.sunbay.nexus.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/**
 * Reference helper for the PGP-encrypted transaction report.
 * <p>
 * It is not used by the SDK client. It calls the {@code gpg} executable (GnuPG 2.x) with
 * key and data file paths, using a temporary isolated keyring that is always deleted.
 * </p>
 *
 * @author andy.li, kiro
 * @since 2026-12-24
 */
public final class PgpUtil {

    private static final long TIMEOUT_SECONDS = 120;

    private PgpUtil() {
    }

    /**
     * Decrypt a PGP file with a private key file.
     *
     * @param encryptedPath  encrypted input file, for example {@code report.csv.gz.pgp}
     * @param privateKeyPath ASCII-armored or binary private key file
     * @param outputPath     decrypted output file, for example {@code report.csv.gz}
     * @param passphrase     private key passphrase, or {@code null} when the key has none
     * @throws IllegalStateException if gpg is missing, a file is missing or gpg fails
     */
    public static void decrypt(String encryptedPath, String privateKeyPath, String outputPath,
                               String passphrase) {
        requireFile(encryptedPath, "Encrypted file");
        requireFile(privateKeyPath, "Private key file");
        Path home = createHome();
        try {
            runGpg(home, null, "--import", privateKeyPath);
            List<String> args = new ArrayList<>();
            if (passphrase != null) {
                args.add("--pinentry-mode");
                args.add("loopback");
                args.add("--passphrase-fd");
                args.add("0");
            }
            args.add("--output");
            args.add(outputPath);
            args.add("--decrypt");
            args.add(encryptedPath);
            runGpg(home, passphrase, args.toArray(new String[0]));
        } finally {
            deleteQuietly(home);
        }
    }

    /**
     * Decrypt a PGP file with a private key that has no passphrase.
     *
     * @param encryptedPath  encrypted input file
     * @param privateKeyPath private key file
     * @param outputPath     decrypted output file
     */
    public static void decrypt(String encryptedPath, String privateKeyPath, String outputPath) {
        decrypt(encryptedPath, privateKeyPath, outputPath, null);
    }

    /**
     * Encrypt a file with a PGP public key file.
     *
     * @param inputPath     file to encrypt
     * @param publicKeyPath ASCII-armored or binary public key file
     * @param outputPath    encrypted output file
     * @throws IllegalStateException if gpg is missing, a file is missing or gpg fails
     */
    public static void encrypt(String inputPath, String publicKeyPath, String outputPath) {
        requireFile(inputPath, "Input file");
        requireFile(publicKeyPath, "Public key file");
        Path home = createHome();
        try {
            runGpg(home, null, "--import", publicKeyPath);
            runGpg(home, null, "--trust-model", "always", "--recipient-file", publicKeyPath,
                    "--output", outputPath, "--encrypt", inputPath);
        } finally {
            deleteQuietly(home);
        }
    }

    private static void requireFile(String path, String label) {
        if (path == null || !Files.isRegularFile(Paths.get(path))) {
            throw new IllegalStateException(label + " not found: " + path);
        }
    }

    private static Path createHome() {
        try {
            try {
                return Files.createTempDirectory("sunbay-gpg-",
                        PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
            } catch (UnsupportedOperationException e) {
                return Files.createTempDirectory("sunbay-gpg-");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Cannot create temporary gpg home: " + e.getMessage(), e);
        }
    }

    private static void runGpg(Path home, String stdin, String... args) {
        List<String> cmd = new ArrayList<>();
        cmd.add("gpg");
        cmd.add("--homedir");
        cmd.add(home.toString());
        cmd.add("--batch");
        cmd.add("--yes");
        cmd.add("--no-tty");
        for (String a : args) {
            cmd.add(a);
        }
        Process process;
        try {
            process = new ProcessBuilder(cmd).redirectErrorStream(true).start();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot run gpg, is GnuPG 2.x installed and on PATH? "
                    + e.getMessage(), e);
        }
        try {
            try (OutputStream in = process.getOutputStream()) {
                if (stdin != null) {
                    in.write((stdin + "\n").getBytes(StandardCharsets.UTF_8));
                }
            } catch (IOException ignored) {
                // gpg may exit before reading stdin; the exit code reports the real failure
            }
            String output;
            try (InputStream out = process.getInputStream()) {
                output = new String(readAll(out), StandardCharsets.UTF_8).trim();
            }
            if (!process.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                process.destroyForcibly();
                throw new IllegalStateException("gpg timed out after " + TIMEOUT_SECONDS + " seconds");
            }
            if (process.exitValue() != 0) {
                throw new IllegalStateException("gpg failed with exit code " + process.exitValue()
                        + ": " + output);
            }
        } catch (IOException e) {
            throw new IllegalStateException("gpg I/O error: " + e.getMessage(), e);
        } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for gpg", e);
        }
    }

    private static byte[] readAll(InputStream in) throws IOException {
        java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
        byte[] chunk = new byte[4096];
        int n;
        while ((n = in.read(chunk)) != -1) {
            buf.write(chunk, 0, n);
        }
        return buf.toByteArray();
    }

    private static void deleteQuietly(Path dir) {
        try {
            Process kill = new ProcessBuilder("gpgconf", "--homedir", dir.toString(), "--kill", "all")
                    .redirectErrorStream(true).start();
            kill.getOutputStream().close();
            readAll(kill.getInputStream());
            kill.waitFor(10, TimeUnit.SECONDS);
        } catch (IOException | InterruptedException ignored) {
            // best effort: stop the temporary gpg-agent before removing its home
        }
        try (Stream<Path> walk = Files.walk(dir)) {
            walk.sorted(Comparator.reverseOrder()).forEach(p -> {
                try {
                    Files.deleteIfExists(p);
                } catch (IOException ignored) {
                    // best effort cleanup
                }
            });
        } catch (IOException ignored) {
            // best effort cleanup
        }
    }
}
