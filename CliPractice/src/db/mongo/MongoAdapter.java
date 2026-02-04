package db.mongo;

import core.config.BackupConfig;
import core.config.RestoreConfig;
import db.adapter.DatabaseAdapter;

public class MongoAdapter implements DatabaseAdapter {

    @Override
    public void testConnection(BackupConfig config) throws Exception {
        System.out.println("Testing MongoDB connection...");
        // Later: use MongoDB Java driver
    }

    @Override
    public void backup(BackupConfig config) throws Exception {
        System.out.println("Performing MongoDB backup...");
        // Later: call mongodump
    }

    @Override
    public void restore(RestoreConfig config) throws Exception {
        System.out.println("Performing MongoDB restore...");
        // Later: call mongorestore
    }
}
