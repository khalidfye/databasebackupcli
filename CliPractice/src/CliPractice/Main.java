package CliPractice;

import core.config.BackupConfig;
import core.config.RestoreConfig;
import core.enums.BackupType;
import core.enums.DatabaseType;
import core.enums.StorageType;
import db.adapter.DatabaseAdapter;
import db.mysql.MySQLAdapter;

public class Main {

    public static void main(String[] args) {
        try {
            // =======================
            // 1️⃣ Backup Configuration
            // =======================
            BackupConfig backupConfig = new BackupConfig(
                DatabaseType.MYSQL,
                "localhost",           // host
                3306,                  // port
                "backup_user",         // username
                "backup_pass",         // password
                "backup_test",         // database name
                BackupType.FULL,       // backup type
                false,                 // compress
                StorageType.LOCAL,     // storage type
                "C:\\db-backups"       // output directory
            );

            // =======================
            // 2️⃣ Create Adapter
            // =======================
            DatabaseAdapter adapter = new MySQLAdapter();

            // =======================
            // 3️⃣ Perform Backup
            // =======================
            System.out.println("Starting MySQL backup...");
            adapter.backup(backupConfig);

            String backupFilePath = backupConfig.getGeneratedBackupFile();
            System.out.println("DEBUG: Generated backup file: [" + backupFilePath + "]");

            
            
            // =======================
            // 4️⃣ Perform Restore
            // =======================
            RestoreConfig restoreConfig = new RestoreConfig();
            restoreConfig.setDatabaseType(DatabaseType.MYSQL);
            restoreConfig.setHost("localhost");
            restoreConfig.setPort(3306);
            restoreConfig.setUsername("backup_user");
            restoreConfig.setPassword("backup_pass");
            restoreConfig.setDatabaseName("backup_test");
            restoreConfig.setBackupFilePath(backupFilePath);

            System.out.println("Starting MySQL restore...");
            adapter.restore(restoreConfig);
            System.out.println("Restore completed successfully!");

        } catch (Exception e) {
            System.err.println("Backup or restore failed:");
            e.printStackTrace();
        }
    }
}
