package CliPractice;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import core.enums.DatabaseType;
import core.enums.BackupType;
import core.enums.StorageType;

@Command(
    name = "cli",
    description = "Main CLI entry point",
    subcommands = { BackupCommand.class, RestoreCommand.class}, 
    mixinStandardHelpOptions = true
)
public class CliPractice implements Runnable {

    @Override
    public void run() {
        System.out.println("Use a subcommand: backup or restore (try --help for options)");
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new CliPractice()).execute(args);
        System.exit(exitCode);
    }
}
