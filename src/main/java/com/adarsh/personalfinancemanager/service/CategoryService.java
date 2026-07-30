package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.ApiResponse;
import com.adarsh.personalfinancemanager.dto.CategoryRequest;
import com.adarsh.personalfinancemanager.entity.Category;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.CategoryAlreadyExistsException;
import com.adarsh.personalfinancemanager.exception.ResourceNotFoundException;
import com.adarsh.personalfinancemanager.repository.CategoryRepository;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ApiResponse addCategory(CategoryRequest request, Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (categoryRepository.existsByNameAndUser(request.getName(), user)) {
            throw new CategoryAlreadyExistsException("Category already exists");
        }

        Category category = Category.builder()
                .name(request.getName())
                .user(user)
                .build();

        categoryRepository.save(category);

        return new ApiResponse("Category added successfully");
    }

    public List<Category> getAllCategories(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return categoryRepository.findByUser(user);
    }

    public ApiResponse updateCategory(Long id,
                                      CategoryRequest request,
                                      Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Category category = categoryRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        if (categoryRepository.existsByNameAndUserAndIdNot(
                request.getName(),
                user,
                id
        )) {
            throw new CategoryAlreadyExistsException(
                    "Category already exists"
            );
        }

        category.setName(request.getName());

        categoryRepository.save(category);

        return new ApiResponse("Category updated successfully");
    }

    public ApiResponse deleteCategory(Long id,
                                      Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Category category = categoryRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        categoryRepository.delete(category);

        return new ApiResponse("Category deleted successfully");
    }

}