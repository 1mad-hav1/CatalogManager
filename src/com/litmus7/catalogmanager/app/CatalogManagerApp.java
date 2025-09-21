package com.litmus7.catalogmanager.app;

import java.util.List;

import com.litmus7.catalogmanager.controller.CatalogManagerController;
import com.litmus7.catalogmanager.dto.Catalog;
import com.litmus7.catalogmanager.dto.Category;
import com.litmus7.catalogmanager.dto.Product;
import com.litmus7.catalogmanager.dto.Response;
import com.litmus7.catalogmanager.dto.Sku;

public class CatalogManagerApp {

	private static CatalogManagerController catalogManagerController = new CatalogManagerController();
	public static void main(String[] args) {
		
////		1. getCatalogById()
//		Response<Catalog> response = catalogManagerController.getCatalogById(1);
//		System.out.println(response.getMessage());
//		if (response.isSuccess())
//			System.out.println(response.getData());
		
////		2. getCatalogRootCategories()
//		Response<List<Category>> response = catalogManagerController.getCatalogRootCategories(1);
//		System.out.println(response.getMessage());
//		if (response.isSuccess())
//			for (Category category : response.getData())
//				System.out.println(category);

////		3. getCategories()
//		Response<List<Category>> response = catalogManagerController.getCategories(1, 3);
//		System.out.println(response.getMessage());
//		if (response.isSuccess())
//			for (Category category : response.getData())
//				System.out.println(category);
		
////		4. getAllProducts()
//		Response<List<Product>> response = catalogManagerController.getAllProducts(1, 3);
//		System.out.println(response.getMessage());
//		if (response.isSuccess())
//			for (Product product : response.getData())
//				System.out.println(product);

//		5. getAllSkus()
		Response<List<Sku>> response = catalogManagerController.getAllSkus(1);
		System.out.println(response.getMessage());
		if (response.isSuccess())
			for (Sku sku : response.getData())
				System.out.println(sku);
	}

}
