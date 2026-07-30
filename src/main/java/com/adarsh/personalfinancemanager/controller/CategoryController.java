package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.ApiResponse;
import com.adarsh.personalfinancemanager.dto.CategoryRequest;
import com.adarsh.personalfinancemanager.entity.Category;
import com.adarsh.personalfinancemanager.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ApiResponse addCategory(@Valid @RequestBody CategoryRequest request,
                                   Authentication authentication) {

        return categoryService.addCategory(request, authentication);
    }

    @GetMapping
    public List<Category> getAllCategories(Authentication authentication) {

        return categoryService.getAllCategories(authentication);
    }

    @PutMapping("/{id}")
    public ApiResponse updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request,
            Authentication authentication) {

        return categoryService.updateCategory(
                id,
                request,
                authentication
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteCategory(
            @PathVariable Long id,
            Authentication authentication) {

        return categoryService.deleteCategory(
                id,
                authentication
        );
    }

}