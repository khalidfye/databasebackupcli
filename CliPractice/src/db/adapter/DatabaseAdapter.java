package db.adapter;

import core.config.BackupConfig;
import core.config.RestoreConfig;

public interface DatabaseAdapter {

    void testConnection(BackupConfig config) throws Exception;

    void backup(BackupConfig config) throws Exception;

    void restore(RestoreConfig config) throws Exception;
}
