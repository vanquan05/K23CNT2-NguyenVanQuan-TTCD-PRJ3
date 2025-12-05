package com.banhangnoithat.repository;

import com.banhangnoithat.nvqmodel.Product;
import com.banhangnoithat.nvqmodel.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(Category category);
}
