package core.config;

import core.enums.DatabaseType;

public class RestoreConfig {
	
	public RestoreConfig() {
	    // No-arg constructor for easy instantiation with setters
	}
    private DatabaseType databaseType;
    private String host;
    private Integer port;
    private String username;
    private String password;
    private String databaseName;
    private String backupFilePath;


    public RestoreConfig (
    		DatabaseType databaseType,
    		String host,
    		Integer port,
    		String username,
    		String password,
    		String databaseName,
    		String backupFilePath ) {
    	
    	this.databaseType = databaseType;
    	this.host = host;
    	this.port = port;
        this.username = username;
        this.password = password;
        this.databaseName = databaseName;
        this.backupFilePath = backupFilePath;
    }

	public DatabaseType getDatabaseType() {
		return databaseType;
	}

	public String getHost() {
		return host;
	}

	public int getPort() {
		return port;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public String getDatabaseName() {
		return databaseName;
	}

	public String getBackupFilePath() {
		return backupFilePath;
	}

	public void setDatabaseType(DatabaseType databaseType) {
		this.databaseType = databaseType;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public void setPort(Integer port) {
		this.port = port;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setDatabaseName(String databaseName) {
		this.databaseName = databaseName;
	}

	public void setBackupFilePath(String backupFilePath) {
		this.backupFilePath = backupFilePath;
	}

}
