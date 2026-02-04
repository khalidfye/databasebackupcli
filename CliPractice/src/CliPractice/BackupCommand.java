package CliPractice;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import core.config.BackupConfig;
import core.enums.BackupType;
import core.enums.DatabaseType;
import core.enums.StorageType;
import controller.BackupController;

@Command(
    name = "backup",
    description = "Performs backup of a database",
    mixinStandardHelpOptions = true
)
public class BackupCommand implements Runnable {

    @Option(names = "--db", required = true, description = "Database type (MYSQL, POSTGRES, MONGO, SQLITE)")
    private DatabaseType databaseType;

    @Option(names = "--host", description = "Database host")
    private String host;

    @Option(names = "--port", description = "Database port")
    private Integer port;

    @Option(names = "--user", description = "Database username")
    private String username;

    @Option(names = "--password", description = "Database password")
    private String password;

    @Option(names = "--database", required = true, description = "Database name")
    private String databaseName;

    @Option(names = "--type", defaultValue = "FULL", description = "Backup type (FULL, INCREMENTAL, DIFFERENTIAL)")
    private BackupType backupType;

    @Option(names = "--compress", description = "Enable compression")
    private boolean compress;

    @Option(names = "--storage", defaultValue = "LOCAL", description = "Storage type (LOCAL, S3, GCS, AZURE)")
    private StorageType storageType;

    @Option(names = "--outputdir", description = "Directory to store backup files")
    private String outputDirectory;

    @Override
    public void run() {
        try {
            // ===== Convert CLI options into BackupConfig =====
            BackupConfig config = new BackupConfig(
                databaseType,
                host,
                port,
                username,
                password,
                databaseName,
                backupType,
                compress,
                storageType,
                outputDirectory
            );

            // ===== Delegate to controller (business logic) =====
            BackupController controller = new BackupController();
            controller.performBackup(config);

            // ===== Optional: print the generated backup file path =====
            String backupFile = config.getGeneratedBackupFile();
            if (backupFile != null) {
                System.out.println("Backup completed successfully: " + backupFile);
            } else {
                System.out.println("Backup completed, but file path not set.");
            }

        } catch (Exception e) {
            System.err.println("Backup failed:");
            e.printStackTrace();
        }
    }
}
