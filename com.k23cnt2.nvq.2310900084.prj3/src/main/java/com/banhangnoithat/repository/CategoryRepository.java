package com.banhangnoithat.repository;

import com.banhangnoithat.nvqmodel.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
