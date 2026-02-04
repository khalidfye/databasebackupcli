package CliPractice;

import java.io.File;
import controller.RestoreController;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import core.enums.DatabaseType;
import core.config.RestoreConfig;
import core.enums.BackupType;
import core.enums.StorageType;


@Command(
    name = "restore",
    description = "Restore a database from a backup",
    mixinStandardHelpOptions = true
)
public class RestoreCommand implements Runnable {

    @Option(names = "--db", required = true, description = "Database type")
    private DatabaseType databaseType;

    @Option(names = "--backup-file", required = true, description = "Path to backup file")
    private File backupFile;

    @Option(names = "--database", required = true, description = "Target database name")
    private String databaseName;
    
    @Option(names = "--host", description = "Database host")
    private String host;
    
    @Option(names = "--port", description = "Database port")
    private Integer port;
    
    @Option(names = "--user", description = "Database username")
    private String username;

    @Option(names = "--password", description = "Database password")
    private String password;
    
    @Option(names = "--backup-filepath", description = "Backup File Path")
    private String backupFilePath;



    @Override
    public void run() {
        RestoreConfig config = new RestoreConfig(
            databaseType,
            host,
            port,
            username,
            password,
            databaseName,
            backupFilePath
        );

        RestoreController controller = new RestoreController();
        controller.performRestore(config);
    }
}
