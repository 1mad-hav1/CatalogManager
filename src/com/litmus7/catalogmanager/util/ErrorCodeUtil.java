package com.litmus7.catalogmanager.util;

import java.util.HashMap;
import java.util.Map;

import com.litmus7.catalogmanager.constant.ErrorCodeConstants;
import com.litmus7.catalogmanager.constant.MessageConstants;


public class ErrorCodeUtil {
	private static final Map<String, String> ERROR_MESSAGES = new HashMap<>();

	static {
		ERROR_MESSAGES.put(ErrorCodeConstants.UNEXPECTED_ERROR_CODE, MessageConstants.UNEXPECTED_ERROR_MESSAGE);
		
		// Database errors
		ERROR_MESSAGES.put(ErrorCodeConstants.DB_CONNECTION_ERROR_CODE, MessageConstants.DB_CONNECTION_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.DB_INSERT_ERROR_CODE, MessageConstants.DB_INSERT_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.DB_FETCH_ERROR_CODE, MessageConstants.DB_FETCH_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.DB_FETCH_ALL_ERROR_CODE, MessageConstants.DB_FETCH_ALL_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.DB_DELETE_ERROR_CODE, MessageConstants.DB_DELETE_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.DB_UPDATE_ERROR_CODE, MessageConstants.DB_UPDATE_ERROR_MESSAGE);
		
		ERROR_MESSAGES.put(ErrorCodeConstants.FILE_NOT_FOUND_ERROR_CODE, MessageConstants.FILE_NOT_FOUND_ERROR_MESSAGE);

		ERROR_MESSAGES.put(ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE, MessageConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_MESSAGE);
		
		ERROR_MESSAGES.put(ErrorCodeConstants.IO_EXCEPTION_ERROR_CODE, MessageConstants.IO_EXCEPTION_ERROR_MESSAGE);

		ERROR_MESSAGES.put(ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, MessageConstants.DB_SQLEXCEPTION_ERROR_MESSAGE);

		ERROR_MESSAGES.put(ErrorCodeConstants.CONFIGURATION_VALUES_MISSING_ERROR_CODE, MessageConstants.CONFIGURATION_VALUES_MISSING_ERROR_MESSAGE);
		
		//Catalog
		ERROR_MESSAGES.put(ErrorCodeConstants.CATALOG_NOT_FOUND_ERROR_CODE, MessageConstants.CATALOG_NOT_FOUND_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.ROOT_CATEGORIES_NOT_FOUND_ERROR_CODE, MessageConstants.ROOT_CATEGORIES_NOT_FOUND_ERROR_MESSAGE);
		
//		Category
		ERROR_MESSAGES.put(ErrorCodeConstants.CATEGORY_NOT_FOUND_ERROR_CODE, MessageConstants.CATEGORY_NOT_FOUND_ERROR_MESSAGE);
		ERROR_MESSAGES.put(ErrorCodeConstants.SUB_CATEGORIES_NOT_FOUND_ERROR_CODE, MessageConstants.SUB_CATEGORIES_NOT_FOUND_ERROR_MESSAGE);
		
//		Products
		ERROR_MESSAGES.put(ErrorCodeConstants.PRODUCTS_NOT_FOUND_ERROR_CODE, MessageConstants.PRODUCTS_NOT_FOUND_ERROR_MESSAGE);
		
//		Skus
		ERROR_MESSAGES.put(ErrorCodeConstants.SKUS_NOT_FOUND_ERROR_CODE, MessageConstants.SKUS_NOT_FOUND_ERROR_MESSAGE);
		
		ERROR_MESSAGES.put(ErrorCodeConstants.RESOURCE_CLOSE_FAILED_ERROR_CODE, MessageConstants.RESOURCE_CLOSE_FAILED_ERROR_MESSAGE);

	}

	public static String getErrorMessage(String errorCode) {
		return ERROR_MESSAGES.getOrDefault(errorCode, "An unexpected error occurred.");
	}
}
