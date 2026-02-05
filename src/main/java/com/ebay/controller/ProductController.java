package com.ebay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ebay.dto.ProductRequest;
import com.ebay.entity.ProductEntity;
import com.ebay.service.ProductService;

@RestController
@RequestMapping("/ebay")
public class ProductController {

	@Autowired
	ProductService productService;

	@PostMapping("/createproduct")
	public String createProduct(@RequestBody ProductRequest productRequest) {
		System.out.println("ProductController.createProduct()");
		String response = productService.createProduct(productRequest);
		return response;
	}

	@GetMapping("/search/{name}")
	public ProductEntity search(@PathVariable("name") String name) {
		System.out.println("ProductController.search()");
		ProductEntity result = productService.searchProduct(name);
		return result;
	}

}
