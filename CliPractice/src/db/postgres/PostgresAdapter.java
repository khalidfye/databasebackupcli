package db.postgres;

import core.config.BackupConfig;
import core.config.RestoreConfig;
import db.adapter.DatabaseAdapter;

public class PostgresAdapter implements DatabaseAdapter {

    @Override
    public void testConnection(BackupConfig config) throws Exception {
        System.out.println("Testing PostgreSQL connection...");
        // Later: test JDBC connection
    }

    @Override
    public void backup(BackupConfig config) throws Exception {
        System.out.println("Performing PostgreSQL backup...");
        // Later: call pg_dump
    }

    @Override
    public void restore(RestoreConfig config) throws Exception {
        System.out.println("Performing PostgreSQL restore...");
        // Later: call pg_restore or psql
    }
}
