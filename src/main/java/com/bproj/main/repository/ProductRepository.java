package com.bproj.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bproj.main.model.Product_Test;

public interface ProductRepository extends JpaRepository<Product_Test, Long>
{

}
