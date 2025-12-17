package com.amdcity.common;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.log4j.PropertyConfigurator;

public class DatabaseUtility {
	private Properties properties = new Properties();
	private static Map<String, String> propertiesMap = new HashMap<>();

	private static DataSource localDataSource = null;
	public DatabaseUtility() {
	}
	
	static {
		try {
			Class.forName("org.mariadb.jdbc.Driver");
//			Class.forName("com.mysql.jdbc.Driver");
			loadApplicationProperties("application.properties");
		} catch (ClassNotFoundException e) {
			throw new RuntimeException(e);
		}
	}
	
	public Connection getConnection() throws Exception {
		Connection connection = DriverManager.getConnection("jdbc:mariadb://localhost:3306/source_crawler", "root",
				"root");
		return connection;
	}
	
	private static void setLocalDataSourceProperties() {
		BasicDataSource ds = new BasicDataSource();
		ds.setUrl(getProperty("local.datasource.url", "jdbc:mariadb://localhost:3306/source_crawler"));
		ds.setUsername(getProperty("local.datasource.username", "root"));
		ds.setPassword(getProperty("local.datasource.password", "root"));

		ds.setMinIdle(Integer.parseInt(getProperty("local.datasource.idle.min", "1")));
		ds.setMaxIdle(Integer.parseInt(getProperty("local.datasource.idle.max", "1")));
		ds.setMaxOpenPreparedStatements(
				Integer.parseInt(getProperty("local.datasource.preparedstatements.maxopen", "100")));
		ds.setDefaultQueryTimeout(Integer.parseInt(getProperty("local.datasource.query.timeout", "30")));
		ds.setMaxTotal(Integer.parseInt(getProperty("local.datasource.max.total", "2")));
		ds.setMinEvictableIdleTimeMillis(
				Integer.parseInt(getProperty("local.datasource.evictable.idle.time", "10000")));
		localDataSource = ds ;
	}
	
	public static void testConnection(DataSource ds) throws SQLException{
		try(Connection connection = ds.getConnection()) {
			PreparedStatement ps = connection.prepareStatement("SELECT NOW()");
			try(ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					System.out.println("==============="+ rs.getString(1));
				} else {
					System.out.println("=============could not find resultset===============");
				}
			}
		}
	}
	
	public static Connection getLocalConnection() {
		if (localDataSource == null) {
			setLocalDataSourceProperties();
			try {
				testConnection(localDataSource);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		Connection con = null;
		try {
			con = localDataSource.getConnection();
			con.setAutoCommit(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con ;
	}
	
	public static void loadApplicationProperties(String propertyName) {
		try {
			Properties properties = new Properties();
			properties.load(new FileInputStream(propertyName));
			PropertyConfigurator.configure(properties);
			Set<String> keys = properties.stringPropertyNames();
			for (String key : keys) {
				propertiesMap.put(key, properties.getProperty(key));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static String getProperty(String key, String defaultProperty) {
		if (propertiesMap.containsKey(key)) {
			return propertiesMap.get(key);
		} else {
			return defaultProperty;
		}
	}

	public static String getProperty1(String key, String defaultValue) {
		String returnValue = "";
		Properties properties = new Properties();

		try (FileInputStream input = new FileInputStream("src/main/resources/application.properties")) {
			properties.load(input);
			returnValue = properties.getProperty(key);
			if (returnValue.isEmpty()) {
				return defaultValue;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return returnValue;
	}

//	protected String getProperty(String key, String defaultValue) {
//		String returnValue = properties.getProperty(key);
//		if (returnValue == null) {
//			returnValue = defaultValue;
//		}
//		return returnValue;
//	}

}
