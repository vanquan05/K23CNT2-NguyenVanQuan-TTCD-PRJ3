package com.banhangnoithat.nvqcontroller;

import com.banhangnoithat.nvqmodel.Category;
import com.banhangnoithat.nvqmodel.Product;
import com.banhangnoithat.repository.CategoryRepository;
import com.banhangnoithat.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    public ProductController(ProductRepository productRepo,
                             CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/products")
    public String listProducts(@RequestParam(required = false) Long categoryId,
                               Model model) {

        List<Category> categories = categoryRepo.findAll();
        model.addAttribute("categories", categories);

        List<Product> products;
        if (categoryId != null) {
            Category cat = categoryRepo.findById(categoryId).orElse(null);
            products = productRepo.findByCategory(cat);
            model.addAttribute("selectedCategoryId", categoryId);
        } else {
            products = productRepo.findAll();
        }

        model.addAttribute("products", products);
        return "products";
    }

    @GetMapping("/products/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));
        model.addAttribute("product", product);
        return "product-detail";
    }
}
