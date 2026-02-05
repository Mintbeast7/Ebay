package com.ebay.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.ebay.dto.ProductRequest;
import com.ebay.entity.ProductEntity;
import com.ebay.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;

	// create
	public String createProduct(ProductRequest productRequest) {
		System.out.println("Inserting from DB...");

		Optional<ProductEntity> product = productRepository.findByName(productRequest.getName());

		if (product.isPresent()) {
			return "Product is already exist" + productRequest.getName();
		}

		ProductEntity entity = new ProductEntity();
		entity.setName(productRequest.getName());
		entity.setPrice(productRequest.getPrice());

		// Save to DB
		productRepository.save(entity);
		return "Product Created Successfully";
	}

	// get
	@Cacheable(value = "products-new", key = "#name", unless = "#result == null")
	public ProductEntity searchProduct(String name) {
		System.out.println("Fetching from DB...");
		ProductEntity response = productRepository.findByName(name)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		return response;
	}

}
