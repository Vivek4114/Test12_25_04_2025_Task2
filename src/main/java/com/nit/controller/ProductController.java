package com.nit.controller;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Product;

@RestController
public class ProductController {
	
	ArrayList<Product> prodlist  = new ArrayList<Product>();
	
	@PostMapping("/product")
	public ResponseEntity<Product> productInfo(@RequestBody Product prod){
		prodlist.add(prod);
				
		return new ResponseEntity<Product>(prod,HttpStatus.CREATED);
				
	}
	

}
