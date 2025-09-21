package com.litmus7.catalogmanager.controller;

import org.apache.logging.log4j.Logger;

import java.util.Collections;
import java.util.List;

import org.apache.logging.log4j.LogManager;

import com.litmus7.catalogmanager.constant.ErrorCodeConstants;
import com.litmus7.catalogmanager.dto.Catalog;
import com.litmus7.catalogmanager.dto.Category;
import com.litmus7.catalogmanager.dto.Product;
import com.litmus7.catalogmanager.dto.Response;
import com.litmus7.catalogmanager.dto.Sku;
import com.litmus7.catalogmanager.exception.CatalogServiceException;
import com.litmus7.catalogmanager.service.CatalogManagerService;
import com.litmus7.catalogmanager.util.ErrorCodeUtil;

public class CatalogManagerController {
	
	private static final CatalogManagerService catalogManagerService = new CatalogManagerService();

	private static final Logger logger = LogManager.getLogger(CatalogManagerController.class);
	
	public Response<Catalog> getCatalogById(int catalogId){
		logger.trace("Entering getCatalogById with catalogId {}", catalogId);
		Response<Catalog> response = new Response<Catalog>(false, ""); 
		if (catalogId <= 0) {
			response.setMessage("Enter valid catalog id");
			logger.error("Invalid catalogId value={} recieved. Error Code: {}", catalogId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		
		try {
			response.setData(catalogManagerService.getCatalogById(catalogId));
			response.setSuccess(true);
			response.setMessage("Catalog with id " + catalogId + " fetched successfully");
			logger.info("Catalog with id {} fetched successfully.", catalogId);
		} catch(CatalogServiceException e) {
//			logger.error(e.getMessage(), e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(e.getErrorCode()));
		}
		catch (Exception e) {
			logger.error("Unexpected error occured while fetching catalog with id {}. Error Code: {}", catalogId, ErrorCodeConstants.UNEXPECTED_ERROR_CODE, e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(ErrorCodeConstants.UNEXPECTED_ERROR_CODE));
		}
		logger.trace("Exiting getCatalogById with catalogId {}", catalogId);
		return response;
		
	}
	
	public Response<List<Category>> getCatalogRootCategories(int catalogId){
		
		logger.trace("Entering getCatalogRootCategories with catalogId {}", catalogId);
		Response<List<Category>> response = new Response<List<Category>>(false, ""); 
		if (catalogId <= 0) {
			response.setMessage("Enter valid catalog id");
			logger.error("Invalid catalogId value={} recieved. Error Code: {}", catalogId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		
		try {
			response.setData(catalogManagerService.getCatalogRootCategories(catalogId));
			Collections.sort(response.getData(), (c1, c2) -> c1.getPriority() - c2.getPriority());
			response.setSuccess(true);
			response.setMessage("Root categories of catalog with id " + catalogId + " fetched successfully");
			logger.info("Root categories of catalog with id {} fetched successfully.", catalogId);
		} catch(CatalogServiceException e) {
//			logger.error(e.getMessage(), e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(e.getErrorCode()));
		}
		catch (Exception e) {
			logger.error("Unexpected error occured while fetching root categories of catalog with id {}. Error Code: {}", catalogId, ErrorCodeConstants.UNEXPECTED_ERROR_CODE, e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(ErrorCodeConstants.UNEXPECTED_ERROR_CODE));
		}
		logger.trace("Exiting getCatalogRootCategories with catalogId {}", catalogId);
		return response;
		
	}

	public Response<List<Category>> getCategories(int catalogId, int categoryId) {
		logger.trace("Entering getCategories with catalogId {} and categoryId {}", catalogId, categoryId);
		Response<List<Category>> response = new Response<List<Category>>(false, ""); 
		if (catalogId <= 0) {
			response.setMessage("Enter valid catalog id");
			logger.error("Invalid catalogId value={} recieved. Error Code: {}", catalogId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		if (categoryId <= 0) {
			response.setMessage("Enter valid category id");
			logger.error("Invalid categoryId value={} recieved. Error Code: {}", categoryId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		
		try {
			response.setData(catalogManagerService.getCategories(catalogId, categoryId));
			Collections.sort(response.getData(), (c1, c2) -> c1.getPriority() - c2.getPriority());
			response.setSuccess(true);
			response.setMessage("Sub categories of category with id " + categoryId + " in catalog with id " + catalogId + " fetched successfully");
			logger.info("Sub categories of category with id {} in catalog with id {} fetched successfully.", categoryId, catalogId);
		} catch(CatalogServiceException e) {
//			logger.error(e.getMessage(), e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(e.getErrorCode()));
		}
		catch (Exception e) {
			logger.error("Unexpected error occured while fetching subcategories of categories with id {} in catalog with id {}. Error Code: {}", categoryId, catalogId, ErrorCodeConstants.UNEXPECTED_ERROR_CODE, e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(ErrorCodeConstants.UNEXPECTED_ERROR_CODE));
		}
		logger.trace("Exiting getCategories with catalogId {} and categoryId {}", catalogId, categoryId);
		return response;
	}

	public Response<List<Product>> getAllProducts(int catalogId, int categoryId) {
		logger.trace("Entering getAllProducts with catalogId {} and categoryId {}", catalogId, categoryId);
		Response<List<Product>> response = new Response<List<Product>>(false, ""); 
		if (catalogId <= 0) {
			response.setMessage("Enter valid catalog id");
			logger.error("Invalid catalogId value={} recieved. Error Code: {}", catalogId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		if (categoryId <= 0) {
			response.setMessage("Enter valid category id");
			logger.error("Invalid categoryId value={} recieved. Error Code: {}", categoryId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		
		try {
			response.setData(catalogManagerService.getAllProducts(catalogId, categoryId));
//			Collections.sort(response.getData(), (c1, c2) -> c1.getPriority() - c2.getPriority());
			response.setSuccess(true);
			response.setMessage("Products in category with id " + categoryId + " in catalog with id " + catalogId + " fetched successfully");
			logger.info("Products in category with id {} in catalog with id {} fetched successfully.", categoryId, catalogId);
		} catch(CatalogServiceException e) {
//			logger.error(e.getMessage(), e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(e.getErrorCode()));
		}
		catch (Exception e) {
			logger.error("Unexpected error occured while fetching products in category with id {} in catalog with id {}. Error Code: {}", categoryId, catalogId, ErrorCodeConstants.UNEXPECTED_ERROR_CODE, e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(ErrorCodeConstants.UNEXPECTED_ERROR_CODE));
		}
		logger.trace("Exiting getAllProducts with catalogId {} and categoryId {}", catalogId, categoryId);
		return response;
	}

	public Response<List<Sku>> getAllSkus(int productId) {
		logger.trace("Entering getAllSkus with productId {} and categoryId {}", productId);
		Response<List<Sku>> response = new Response<List<Sku>>(false, ""); 
	
		if (productId <= 0) {
			response.setMessage("Enter valid category id");
			logger.error("Invalid product id value={} recieved. Error Code: {}", productId, ErrorCodeConstants.ILLEGAL_ARGUMENT_EXCEPTION_ERROR_CODE);
			return response;
		}
		
		try {
			response.setData(catalogManagerService.getAllSkus(productId));
//			Collections.sort(response.getData(), (c1, c2) -> c1.getPriority() - c2.getPriority());
			response.setSuccess(true);
			response.setMessage("Skus for products with id " + productId + " fetched successfully");
			logger.info("Skus for products with id {} fetched successfully.", productId);
		} catch(CatalogServiceException e) {
//			logger.error(e.getMessage(), e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(e.getErrorCode()));
		}
		catch (Exception e) {
			logger.error("Unexpected error occured while fetching skus for product with id {}. Error Code: {}", productId, ErrorCodeConstants.UNEXPECTED_ERROR_CODE, e);
			response.setMessage(ErrorCodeUtil.getErrorMessage(ErrorCodeConstants.UNEXPECTED_ERROR_CODE));
		}
		logger.trace("Exiting getAllSkus with productId", productId);
		return response;
	}
	
}
