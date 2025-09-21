package com.litmus7.catalogmanager.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.litmus7.catalogmanager.constant.ErrorCodeConstants;
import com.litmus7.catalogmanager.exception.DatabaseException;

public class DatabaseUtil {
	
	private static final Logger logger = LogManager.getLogger(DatabaseUtil.class);
	
	private static final Properties properties = new Properties();
    private static String url;
    private static String user;
    private static String password;
    
    private static final String DB_PROPERTIES_FILE_NAME = "db.properties";
    
    static {
        try (InputStream input = DatabaseUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new FileNotFoundException("db.properties not found in classpath");
            }
            properties.load(input);
            url = properties.getProperty("url");
            user = properties.getProperty("user");
            password = properties.getProperty("password");
        } catch (FileNotFoundException e) {
            logger.error("Database Configuration file {} was not found in classpath. Error code: {}", 
                         DB_PROPERTIES_FILE_NAME, ErrorCodeConstants.FILE_NOT_FOUND_ERROR_CODE, e);
        } catch (IOException e) {
            logger.error("Failed to load Database Configuration values due to IO error. Error code: {}", 
                         ErrorCodeConstants.IO_EXCEPTION_ERROR_CODE, e);
        }
    }


	
	public static Connection getConnection() throws DatabaseException{
		
		if (url == null || user == null || password == null) {
			logger.error("Database configuration values are missing in file {}. Error code: {}", DB_PROPERTIES_FILE_NAME, ErrorCodeConstants.CONFIGURATION_VALUES_MISSING_ERROR_CODE);
            throw new DatabaseException("Database configuration file is missing required values", ErrorCodeConstants.DB_CONNECTION_ERROR_CODE);
        }
		
        try {
			return DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			logger.error("Failed to establish database connection. Error code: {}",ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new DatabaseException("Failed to establish database connection", e, ErrorCodeConstants.DB_CONNECTION_ERROR_CODE);
		}
	}
}

