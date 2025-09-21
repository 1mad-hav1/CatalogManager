package com.litmus7.catalogmanager.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.litmus7.catalogmanager.constant.ErrorCodeConstants;
import com.litmus7.catalogmanager.dao.CatalogManagerDao;
import com.litmus7.catalogmanager.dto.Catalog;
import com.litmus7.catalogmanager.dto.Category;
import com.litmus7.catalogmanager.dto.Product;
import com.litmus7.catalogmanager.dto.Sku;
import com.litmus7.catalogmanager.exception.CatalogManagerDaoException;
import com.litmus7.catalogmanager.exception.CatalogServiceException;
import com.litmus7.catalogmanager.exception.DatabaseException;
import com.litmus7.catalogmanager.util.DatabaseUtil;

public class CatalogManagerService {

	private static final CatalogManagerDao catalogManagerDao = new CatalogManagerDao();
	private static final Logger logger = LogManager.getLogger(CatalogManagerService.class);

	public Catalog getCatalogById(int catalogId) throws CatalogServiceException {
		Catalog catalog = null;
		try (Connection connection = DatabaseUtil.getConnection()){
			catalog = catalogManagerDao.getCatalogById(catalogId, connection);
			if (catalog == null) {
				logger.info("No catalog with specified id {} found", catalogId);
				throw new CatalogServiceException("No catalog with specified id " + catalogId +" found", ErrorCodeConstants.CATALOG_NOT_FOUND_ERROR_CODE);
			}
			logger.info("Successfully fetched catalog with id: {}", catalogId);
		} catch (DatabaseException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (CatalogManagerDaoException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (SQLException e) {
			logger.warn("Error occured while closing the resources. Error code: {}", ErrorCodeConstants.RESOURCE_CLOSE_FAILED_ERROR_CODE, e);
		}
		return catalog;
	}

	public List<Category> getCatalogRootCategories(int catalogId) throws CatalogServiceException {
		List<Category> rootCategories = null;
		try (Connection connection = DatabaseUtil.getConnection()) {
			if (catalogManagerDao.getCatalogById(catalogId, connection) == null) {
				logger.info("No catalog with specified id {} found", catalogId);
				throw new CatalogServiceException("No catalog with specified id " + catalogId +" found", ErrorCodeConstants.CATALOG_NOT_FOUND_ERROR_CODE);
			}
			rootCategories = catalogManagerDao.getCatalogRootCategories(catalogId, connection);
			if (rootCategories.isEmpty()) {
				logger.info("No root categories for catalog with specified id {} found", catalogId);
				throw new CatalogServiceException("No catalog with specified id " + catalogId +" found", ErrorCodeConstants.ROOT_CATEGORIES_NOT_FOUND_ERROR_CODE);
			}
			logger.info("Successfully fetched root categories for catalog with id: {}", catalogId);
		} catch (DatabaseException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (CatalogManagerDaoException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (SQLException e) {
			logger.warn("Error occured while closing the resources. Error code: {}", ErrorCodeConstants.RESOURCE_CLOSE_FAILED_ERROR_CODE, e);
		}
		return rootCategories;
	}

	public List<Category> getCategories(int catalogId, int categoryId) throws CatalogServiceException {
		List<Category> subCategories = null;
		try (Connection connection = DatabaseUtil.getConnection()) {
			if (catalogManagerDao.getCatalogById(catalogId, connection) == null) {
				logger.info("No catalog with specified id {} found", catalogId);
				throw new CatalogServiceException("No catalog with specified id " + catalogId +" found", ErrorCodeConstants.CATALOG_NOT_FOUND_ERROR_CODE);
			}
			
//			Check whether the category is present in the catalog or not
			
			subCategories = catalogManagerDao.getCategories(catalogId, categoryId, connection);
			if (subCategories.isEmpty()) {
				logger.info("No subcategories for category with id {} in catalog with id {} found", categoryId, catalogId);
				throw new CatalogServiceException("No subcategories for category with id " + categoryId +" in catalog with id " + catalogId + " found", ErrorCodeConstants.SUB_CATEGORIES_NOT_FOUND_ERROR_CODE);
			}
			logger.info("Successfully fetched subcategories for category with id: {} in catalog with id {}", categoryId, catalogId);
		} catch (DatabaseException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (CatalogManagerDaoException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (SQLException e) {
			logger.warn("Error occured while closing the resources. Error code: {}", ErrorCodeConstants.RESOURCE_CLOSE_FAILED_ERROR_CODE, e);
		}
		return subCategories;
	}

	public List<Product> getAllProducts(int catalogId, int categoryId) throws CatalogServiceException {
		List<Product> products = null;
		try (Connection connection = DatabaseUtil.getConnection()) {
			if (catalogManagerDao.getCatalogById(catalogId, connection) == null) {
				logger.info("No catalog with specified id {} found", catalogId);
				throw new CatalogServiceException("No catalog with specified id " + catalogId +" found", ErrorCodeConstants.CATALOG_NOT_FOUND_ERROR_CODE);
			}
			
//			Check whether the category is present in the catalog or not
			
			products = catalogManagerDao.getAllProducts(catalogId, categoryId, connection);
			if (products.isEmpty()) {
				logger.info("No products for category with id {} in catalog with id {} found", categoryId, catalogId);
				throw new CatalogServiceException("No products for category with id " + categoryId +" in catalog with id " + catalogId + " found", ErrorCodeConstants.PRODUCTS_NOT_FOUND_ERROR_CODE);
			}
			logger.info("Successfully fetched products for category with id: {} in catalog with id {}", categoryId, catalogId);
		} catch (DatabaseException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (CatalogManagerDaoException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (SQLException e) {
			logger.warn("Error occured while closing the resources. Error code: {}", ErrorCodeConstants.RESOURCE_CLOSE_FAILED_ERROR_CODE, e);
		}
		return products;
	}

	public List<Sku> getAllSkus(int productId) throws CatalogServiceException {
		List<Sku> skus = null;
		try (Connection connection = DatabaseUtil.getConnection()) {
			Product product = catalogManagerDao.getProductById(productId, connection);
			if (product == null) {
				logger.info("No product with specified id {} found", productId);
				throw new CatalogServiceException("No product with specified id " + productId +" found", ErrorCodeConstants.CATALOG_NOT_FOUND_ERROR_CODE);
			}
			
			skus = catalogManagerDao.getAllSkus(productId, connection);
			if (skus.isEmpty()) {
				logger.info("No skus for product with id {} found", productId);
				throw new CatalogServiceException("No skus for product with id " + productId + " found", ErrorCodeConstants.SKUS_NOT_FOUND_ERROR_CODE);
			}
			logger.info("Successfully fetched skus for product with id: {}", productId);
		} catch (DatabaseException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (CatalogManagerDaoException e) {
//			logger.error(e.getMessage(),e);
			throw new CatalogServiceException(e.getMessage(), e, e.getErrorCode());
		} catch (SQLException e) {
			logger.warn("Error occured while closing the resources. Error code: {}", ErrorCodeConstants.RESOURCE_CLOSE_FAILED_ERROR_CODE, e);
		}
		return skus;
	}

}
