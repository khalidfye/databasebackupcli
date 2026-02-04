package controller;

import core.config.BackupConfig;
import db.adapter.DatabaseAdapter;
import db.factory.DatabaseAdapterFactory;

public class BackupController {

    public void performBackup(BackupConfig config) {

        try {
            DatabaseAdapter adapter =
                DatabaseAdapterFactory.getAdapter(
                    config.getDatabaseType()
                );

            adapter.testConnection(config);
            adapter.backup(config);

        } catch (Exception e) {
            System.err.println("Backup failed: " + e.getMessage());
        }
    }
}
