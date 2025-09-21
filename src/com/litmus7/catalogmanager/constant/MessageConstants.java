package com.litmus7.catalogmanager.constant;

public class MessageConstants {

	public static final String UNEXPECTED_ERROR_MESSAGE = "An unexpected error occurred. Please try again later.";

	// Database
	public static final String DB_CONNECTION_ERROR_MESSAGE = "Failed to establish a connection with the database.";
	public static final String DB_INSERT_ERROR_MESSAGE = "An error occurred while inserting data into the database.";
	public static final String DB_FETCH_ERROR_MESSAGE = "An error occurred while fetching data from the database.";
	public static final String DB_FETCH_ALL_ERROR_MESSAGE = "An error occurred while fetching all records from the database.";
	public static final String DB_DELETE_ERROR_MESSAGE = "An error occurred while deleting data from the database.";
	public static final String DB_UPDATE_ERROR_MESSAGE = "An error occurred while updating data in the database.";

	public static final String FILE_NOT_FOUND_ERROR_MESSAGE = "The specified file was not found.";

	public static final String ILLEGAL_ARGUMENT_EXCEPTION_ERROR_MESSAGE = "Inappropriate value received as argument";
	
	public static final String IO_EXCEPTION_ERROR_MESSAGE = "An I/O error occurred while processing the request.";

	public static final String DB_SQLEXCEPTION_ERROR_MESSAGE = "A database SQL exception occurred.";

	public static final String CONFIGURATION_VALUES_MISSING_ERROR_MESSAGE = "Required configuration values are missing.";

	public static final String RESOURCE_CLOSE_FAILED_ERROR_MESSAGE = "Error occured while closing the resources";
	
	//Catalog
	public static final String CATALOG_NOT_FOUND_ERROR_MESSAGE = "Catalog with the specified id not found";
	public static final String ROOT_CATEGORIES_NOT_FOUND_ERROR_MESSAGE = "Root categories for the catalog with the specified id not found";
	
//	Category
	public static final String CATEGORY_NOT_FOUND_ERROR_MESSAGE = "Category with the specified id was not found";
	public static final String SUB_CATEGORIES_NOT_FOUND_ERROR_MESSAGE = "Subcategories for the category with the specified id was not found";

//	Products
	public static final String PRODUCTS_NOT_FOUND_ERROR_MESSAGE = "No products with the specified id was found";

//	Skus
	public static final String SKUS_NOT_FOUND_ERROR_MESSAGE = "No skus for the specified product was found";
}
