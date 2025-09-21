package com.litmus7.catalogmanager.constant;

public class SqlConstants {
	
//	Catalog table
	public static String CATALOG_ID_COLUMN_NAME = "catalog_id";
	public static String CATALOG_NAME_COLUMN_NAME = "catalog_name";
	public static String CATALOG_START_DATE_COLUMN_NAME = "start_date";
	public static String CATALOG_END_DATE_COLUMN_NAME = "end_date";
	public static String CATALOG_IS_ACTIVE_COLUMN_NAME = "is_active";
	
//	Category table
	public static String CATEGORY_ID_COLUMN_NAME = "category_id";
	public static String CATEGORY_NAME_COLUMN_NAME = "category_name";
	public static String CATEGORY_DESCRIPTION_COLUMN_NAME = "category_description";
	
//	CatelogRootCategoryMapping table
	public static String ROOT_CATEGORY_PRIORITY_COLUMN_NAME = "priority";
	
//	ParentChildCategoryMapping table
	public static String SUB_CATEGORY_PRIORITY_COLUMN_NAME = "priority";
	
//	Product table
	public static String PRODUCT_ID_COLUMN_NAME = "product_id";
	public static String PRODUCT_NAME_COLUMN_NAME = "product_name";
	public static String PRODUCT_DESCRIPTION_COLUMN_NAME = "product_description";
	
//	Sku table
	public static String SKU_ID_COLUMN_NAME = "sku_id";
	public static String SKU_PRODUCT_ID_COLUMN_NAME = "product_id";
	public static String SKU_PRICE_COLUMN_NAME = "price";
	public static String SKU_QUANTITY_COLUMN_NAME = "quantity";
	
//	Sku attribute table
	public static String SKU_ATTRIBUTE_NAME_COLUMN_NAME = "attribute_name";
	public static String SKU_ATTRIBUTE_VALUE = "value";
	
//	Queries
	public static String SELECT_CATALOG_BY_ID_QUERY_STRING = "select catalog_id, catalog_name, start_date, end_date, is_active from Catalog where catalog_id  = ?";
	
	public static final String SELECT_CATALOG_ROOT_CATEGORIES_QUERY_STRING = "select ca.category_id, ca.category_name, ca.category_description, crm.priority from "
			+ "CatalogRootCategoryMapping crm inner join Category ca on crm.category_id = ca.category_id where crm.catalog_id = ?";
	
	public static final String SELECT_SUB_CATEGORIES_QUERY_STRING = "select ca.category_id, ca.category_name, ca.category_description, pcm.priority from "
			+ "Category ca inner join ParentChildCategoryMapping pcm on ca.category_id = pcm.child_category_id where pcm.parent_category_id = ? and pcm.catalog_id = ? ";
	
	public static final String SELECT_ALL_PRODUCTS_QUERY_STRING = "select p.product_id, p.product_name, p.product_description from "
			+ "Product p inner join CategoryProductMapping cpm on p.product_id = cpm.product_id where cpm.category_id = ? and cpm.catalog_id = ? ";
	
	public static final String SELECT_PRODUCT_BY_ID = "select product_id, product_name, product_description from Product where product_id = ?";
	
	public static final String SELECT_ALL_SKUS_QUERY_STRING = "select s.sku_id, s.product_id, s.price, s.quantity from "
			+ "Sku s inner join Product p on s.product_id = p.product_id where p.product_id = ?";
	
	public static final String SELECT_SKU_ATTRIBUTES_QUERY_STRING = "select attribute_name, value from "
			+ "Sku s inner join SkuAttributeMapping sam on s.sku_id = sam.sku_id where s.sku_id = ?";

}
