package com.litmus7.catalogmanager.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.litmus7.catalogmanager.constant.ErrorCodeConstants;
import com.litmus7.catalogmanager.constant.SqlConstants;
import com.litmus7.catalogmanager.dto.Catalog;
import com.litmus7.catalogmanager.dto.Category;
import com.litmus7.catalogmanager.dto.Product;
import com.litmus7.catalogmanager.dto.Sku;
import com.litmus7.catalogmanager.exception.CatalogManagerDaoException;

public class CatalogManagerDao {

	private static final Logger logger = LogManager.getLogger(CatalogManagerDao.class);

	public Catalog getCatalogById(int catalogId, Connection connection) throws CatalogManagerDaoException {
		try (PreparedStatement selectStatement = connection
				.prepareStatement(SqlConstants.SELECT_CATALOG_BY_ID_QUERY_STRING)) {

			selectStatement.setInt(1, catalogId);
			ResultSet catalogRs = selectStatement.executeQuery();
			Catalog catalog = null;
			if (catalogRs.next()) {
				String catalogName = catalogRs.getString(SqlConstants.CATALOG_NAME_COLUMN_NAME);
				LocalDate catalogStartDate = LocalDate
						.parse(catalogRs.getString(SqlConstants.CATALOG_START_DATE_COLUMN_NAME));
				LocalDate catalogEndDate = LocalDate
						.parse(catalogRs.getString(SqlConstants.CATALOG_END_DATE_COLUMN_NAME));
				boolean catalogIsActive = catalogRs.getBoolean(SqlConstants.CATALOG_IS_ACTIVE_COLUMN_NAME);
				catalog = new Catalog(catalogId, catalogName, catalogStartDate, catalogEndDate, catalogIsActive);
			}

			return catalog;

		} catch (SQLException e) {
			logger.error("{}. Error Code: {}", e.getMessage(), ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new CatalogManagerDaoException(e.getMessage(), e, ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE);
		}
	}

	public List<Category> getCatalogRootCategories(int catalogId, Connection connection)
			throws CatalogManagerDaoException {
		try (PreparedStatement selectStatement = connection
				.prepareStatement(SqlConstants.SELECT_CATALOG_ROOT_CATEGORIES_QUERY_STRING)) {

			selectStatement.setInt(1, catalogId);
			ResultSet categoriesRs = selectStatement.executeQuery();
			List<Category> categories = new ArrayList<>();
			String categoryName, categoryDescription;
			int categoryId, priority;
			while (categoriesRs.next()) {
				categoryId = categoriesRs.getInt(SqlConstants.CATEGORY_ID_COLUMN_NAME);
				categoryName = categoriesRs.getString(SqlConstants.CATEGORY_NAME_COLUMN_NAME);
				categoryDescription = categoriesRs.getString(SqlConstants.CATEGORY_DESCRIPTION_COLUMN_NAME);
				priority = categoriesRs.getInt(SqlConstants.ROOT_CATEGORY_PRIORITY_COLUMN_NAME);
				categories.add(new Category(categoryId, categoryName, categoryDescription, priority));
			}

			return categories;

		} catch (SQLException e) {
			logger.error("{}. Error Code: {}", e.getMessage(), ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new CatalogManagerDaoException(e.getMessage(), e, ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE);
		}
	}

	public List<Category> getCategories(int catalogId, int categoryId, Connection connection)
			throws CatalogManagerDaoException {
		try (PreparedStatement selectStatement = connection
				.prepareStatement(SqlConstants.SELECT_SUB_CATEGORIES_QUERY_STRING)) {

			selectStatement.setInt(1, categoryId);
			selectStatement.setInt(2, catalogId);
			ResultSet subCategoriesRs = selectStatement.executeQuery();
			List<Category> subCategories = new ArrayList<>();
			String subCategoryName, subCategoryDescription;
			int subCategoryId, subCategoryPriority;
			while (subCategoriesRs.next()) {
				subCategoryId = subCategoriesRs.getInt(SqlConstants.CATEGORY_ID_COLUMN_NAME);
				subCategoryName = subCategoriesRs.getString(SqlConstants.CATEGORY_NAME_COLUMN_NAME);
				subCategoryDescription = subCategoriesRs.getString(SqlConstants.CATEGORY_DESCRIPTION_COLUMN_NAME);
				subCategoryPriority = subCategoriesRs.getInt(SqlConstants.SUB_CATEGORY_PRIORITY_COLUMN_NAME);
				subCategories
						.add(new Category(subCategoryId, subCategoryName, subCategoryDescription, subCategoryPriority));
			}

			return subCategories;

		} catch (SQLException e) {
			logger.error("{}. Error Code: {}", e.getMessage(), ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new CatalogManagerDaoException(e.getMessage(), e, ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE);
		}
	}

	public List<Product> getAllProducts(int catalogId, int categoryId, Connection connection)
			throws CatalogManagerDaoException {
		try (PreparedStatement selectStatement = connection
				.prepareStatement(SqlConstants.SELECT_ALL_PRODUCTS_QUERY_STRING)) {

			selectStatement.setInt(1, categoryId);
			selectStatement.setInt(2, catalogId);
			ResultSet productsRs = selectStatement.executeQuery();
			List<Product> products = new ArrayList<>();
			String productName, productDescription;
			int productId;
			while (productsRs.next()) {
				productId = productsRs.getInt(SqlConstants.PRODUCT_ID_COLUMN_NAME);
				productName = productsRs.getString(SqlConstants.PRODUCT_NAME_COLUMN_NAME);
				productDescription = productsRs.getString(SqlConstants.PRODUCT_DESCRIPTION_COLUMN_NAME);
				products.add(new Product(productId, productName, productDescription));
			}

			return products;

		} catch (SQLException e) {
			logger.error("{}. Error Code: {}", e.getMessage(), ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new CatalogManagerDaoException(e.getMessage(), e, ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE);
		}
	}

	public Product getProductById(int productId, Connection connection) throws CatalogManagerDaoException {
		try (PreparedStatement selectStatement = connection
				.prepareStatement(SqlConstants.SELECT_PRODUCT_BY_ID)) {

			selectStatement.setInt(1, productId);
			ResultSet productRs = selectStatement.executeQuery();
			Product product = null;
			String productName, productDescription;
			if (productRs.next()) {
				productId = productRs.getInt(SqlConstants.PRODUCT_ID_COLUMN_NAME);
				productName = productRs.getString(SqlConstants.PRODUCT_NAME_COLUMN_NAME);
				productDescription = productRs.getString(SqlConstants.PRODUCT_DESCRIPTION_COLUMN_NAME);
				product = new Product(productId, productName, productDescription);
			}

			return product;

		} catch (SQLException e) {
			logger.error("{}. Error Code: {}", e.getMessage(), ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new CatalogManagerDaoException(e.getMessage(), e, ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE);
		}
	}

	public List<Sku> getAllSkus(int productId, Connection connection) throws CatalogManagerDaoException {
		try (PreparedStatement selectSkusStatement = connection
				.prepareStatement(SqlConstants.SELECT_ALL_SKUS_QUERY_STRING);
				PreparedStatement selectAttributesStatement = connection
						.prepareStatement(SqlConstants.SELECT_SKU_ATTRIBUTES_QUERY_STRING)) {

			selectSkusStatement.setInt(1, productId);
			ResultSet skusRs = selectSkusStatement.executeQuery();
			List<Sku> skus = new ArrayList<>();
			int skuId, quantity;
			double price;
			while (skusRs.next()) {
				skuId = skusRs.getInt(SqlConstants.SKU_ID_COLUMN_NAME);
				price = skusRs.getDouble(SqlConstants.SKU_PRICE_COLUMN_NAME);
				quantity = skusRs.getInt(SqlConstants.SKU_QUANTITY_COLUMN_NAME);

				Map<String, String> attributes = new HashMap<String, String>();
				selectAttributesStatement.setInt(1, skuId);
				ResultSet attributesRs = selectAttributesStatement.executeQuery();
				while (attributesRs.next()) {
					attributes.put(attributesRs.getString(SqlConstants.SKU_ATTRIBUTE_NAME_COLUMN_NAME),
							attributesRs.getString(SqlConstants.SKU_ATTRIBUTE_VALUE));
				}
				skus.add(new Sku(skuId, productId, attributes, price, quantity));
			}

			return skus;

		} catch (SQLException e) {
			logger.error("{}. Error Code: {}", e.getMessage(), ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE, e);
			throw new CatalogManagerDaoException(e.getMessage(), e, ErrorCodeConstants.DB_SQLEXCEPTION_ERROR_CODE);
		}
	}
}
