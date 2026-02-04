package db.mysql;

import core.config.BackupConfig;
import core.config.RestoreConfig;
import db.adapter.DatabaseAdapter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class MySQLAdapter implements DatabaseAdapter {

    private static final String MYSQLDUMP_PATH = "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysqldump.exe";
    private static final String MYSQL_PATH = "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysql.exe";

    // =========================
    // Test connection (placeholder)
    // =========================
    @Override
    public void testConnection(BackupConfig config) throws Exception {
        System.out.println("Testing MySQL connection...");
        // TODO: Implement JDBC connection test if desired
    }

    // =========================
    // Backup
    // =========================
    @Override
    public void backup(BackupConfig config) throws Exception {
        System.out.println("Performing MySQL backup...");

        validateConfig(config); // fail-fast

        // Ensure output directory exists
        File outputDir = new File(config.getOutputDirectory());
        if (!outputDir.exists() && !outputDir.mkdirs()) {
            throw new RuntimeException("Failed to create output directory: " + outputDir.getAbsolutePath());
        }

        // Build backup file
        File backupFile = new File(outputDir, buildBackupFileName(config));
        config.setGeneratedBackupFile(backupFile.getAbsolutePath());

        System.out.println("Writing backup to: " + backupFile.getAbsolutePath());

        // Build mysqldump command
        ProcessBuilder pb = new ProcessBuilder(
                MYSQLDUMP_PATH,
                "--no-tablespaces",
                "-h", config.getHost(),
                "-P", String.valueOf(config.getPort()),
                "-u", config.getUsername(),
                "-p" + config.getPassword(),
                config.getDatabaseName()
        );
        pb.redirectOutput(backupFile); // write to file
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        pb.redirectErrorStream(true);

        // Execute backup
        Process process = pb.start();
        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new RuntimeException("MYSQL backup failed with exit code " + exitCode);
        }

        System.out.println("MySQL backup completed successfully: " + backupFile.getAbsolutePath());
    }

    // =========================
    // Restore
    // =========================
    @Override
    public void restore(RestoreConfig config) throws Exception {
        validateRestoreConfig(config);

        File backupFile = new File(config.getBackupFilePath());
        System.out.println("Performing MySQL restore...");
        System.out.println("Validating restore file: " + backupFile.getAbsolutePath());

        // Step 1: Create database if missing
        List<String> createDbCmd = Arrays.asList(
                MYSQL_PATH,
                "-u", config.getUsername(),
                "-p" + config.getPassword(),
                "-e", "CREATE DATABASE IF NOT EXISTS `" + config.getDatabaseName() + "`;"
        );

        System.out.println("Creating database if missing:");
        System.out.println(createDbCmd);

        ProcessBuilder pbCreate = new ProcessBuilder(createDbCmd);
        pbCreate.inheritIO();
        Process processCreate = pbCreate.start();
        int exitCreate = processCreate.waitFor();
        if (exitCreate != 0) {
            throw new RuntimeException("Failed to create database, exit code: " + exitCreate);
        }

        // Step 2: Restore backup
        List<String> restoreCmd = Arrays.asList(
                MYSQL_PATH,
                "-u", config.getUsername(),
                "-p" + config.getPassword(),
                config.getDatabaseName()
        );

        System.out.println("Restoring backup using command:");
        System.out.println(restoreCmd);
        System.out.println("Backup file: " + backupFile.getAbsolutePath());

        ProcessBuilder pbRestore = new ProcessBuilder(restoreCmd);
        pbRestore.redirectInput(backupFile); // input from SQL file
        pbRestore.inheritIO();

        Process processRestore = pbRestore.start();
        int exitRestore = processRestore.waitFor();

        if (exitRestore != 0) {
            throw new RuntimeException("MySQL restore failed with exit code: " + exitRestore);
        }

        System.out.println("MySQL restore completed successfully!");
    }

    // =========================
    // BackupConfig validation
    // =========================
    private void validateConfig(BackupConfig config) {
        if (config == null) throw new IllegalArgumentException("BackupConfig must not be null");
        if (isBlank(config.getHost())) throw new IllegalArgumentException("MySQL host is required");
        if (config.getPort() == null || config.getPort() <= 0) throw new IllegalArgumentException("MySQL port must be valid");
        if (isBlank(config.getUsername())) throw new IllegalArgumentException("MySQL username is required");
        if (isBlank(config.getDatabaseName())) throw new IllegalArgumentException("MySQL database name is required");
        if (isBlank(config.getOutputDirectory())) throw new IllegalArgumentException("Output directory is required");
    }

    // =========================
    // RestoreConfig validation
    // =========================
    private void validateRestoreConfig(RestoreConfig config) {
        if (config == null) throw new IllegalArgumentException("RestoreConfig must not be null");
        if (isBlank(config.getHost())) throw new IllegalArgumentException("MySQL host is required");
        if (config.getPort() <= 0) {
            throw new IllegalArgumentException("MySQL port must be valid");
        }


        if (isBlank(config.getUsername())) throw new IllegalArgumentException("MySQL username is required");
        if (isBlank(config.getDatabaseName())) throw new IllegalArgumentException("MySQL database name is required");
        if (isBlank(config.getBackupFilePath())) throw new IllegalArgumentException("Backup file path is required");

        File backupFile = new File(config.getBackupFilePath());
        if (!backupFile.exists() || !backupFile.isFile()) {
            throw new IllegalArgumentException("Backup file does not exist: " + backupFile.getAbsolutePath());
        }
    }

    // =========================
    // Helpers
    // =========================
    private String buildBackupFileName(BackupConfig config) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        return "mysql_" + config.getDatabaseName() + "_" + timestamp + ".sql";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
