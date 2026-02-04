package db.factory;

import core.enums.DatabaseType;
import db.adapter.DatabaseAdapter;
import db.mysql.MySQLAdapter;
import db.postgres.PostgresAdapter;
import db.mongo.MongoAdapter;

public class DatabaseAdapterFactory {

    public static DatabaseAdapter getAdapter(DatabaseType databaseType) {

        switch (databaseType) {
            case MYSQL:
                return new MySQLAdapter();

            case POSTGRES:
                return new PostgresAdapter();

            case MONGO:
                return new MongoAdapter();

            default:
                throw new IllegalArgumentException(
                    "Unsupported database type: " + databaseType
                );
        }
    }
}
