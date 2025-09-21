package com.litmus7.catalogmanager.constant;

public class ErrorCodeConstants {

	public static final String UNEXPECTED_ERROR_CODE = "ERR-UNEXPECTED";

	// Database
	public static final String DB_CONNECTION_ERROR_CODE = "DB-100";
    public static final String DB_INSERT_ERROR_CODE = "DB-200";
    public static final String DB_FETCH_ERROR_CODE = "DB-201";
    public static final String DB_FETCH_ALL_ERROR_CODE = "DB-201";
    public static final String DB_DELETE_ERROR_CODE = "DB-202";
    public static final String DB_UPDATE_ERROR_CODE = "DB-203";

	// Files
	public static final String FILE_NOT_FOUND_ERROR_CODE = "FL-100";

	public static final String IO_EXCEPTION_ERROR_CODE = "IO-100";

	public static final String ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE = "ILA-100";
	
	public static final String DB_SQLEXCEPTION_ERROR_CODE = "SQL-100";

	public static final String CONFIGURATION_VALUES_MISSING_ERROR_CODE = "CONF-100";

	public static final String RESOURCE_CLOSE_FAILED_ERROR_CODE = "RCL-100";
	
	//Catalog
	public static final String CATALOG_NOT_FOUND_ERROR_CODE = "CAT-100";
	public static final String ROOT_CATEGORIES_NOT_FOUND_ERROR_CODE = "CAT-101";
	
	
//	Category
	public static final String CATEGORY_NOT_FOUND_ERROR_CODE = "CTG-100";
	public static final String SUB_CATEGORIES_NOT_FOUND_ERROR_CODE = "CTG-101";
	
//	Products
	public static final String PRODUCTS_NOT_FOUND_ERROR_CODE = "PRD-100";

//	Skus
	public static final String SKUS_NOT_FOUND_ERROR_CODE = "SKU-100";
}
