package controller;

import core.config.RestoreConfig;
import db.adapter.DatabaseAdapter;
import db.factory.DatabaseAdapterFactory;

public class RestoreController {

    public void performRestore(RestoreConfig config) {

        try {
            DatabaseAdapter adapter =
                DatabaseAdapterFactory.getAdapter(
                    config.getDatabaseType()
                );

            adapter.restore(config);

        } catch (Exception e) {
            System.err.println("Restore failed: " + e.getMessage());
        }
    }
}