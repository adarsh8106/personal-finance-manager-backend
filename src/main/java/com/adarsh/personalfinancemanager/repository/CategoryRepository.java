package com.adarsh.personalfinancemanager.repository;

import com.adarsh.personalfinancemanager.entity.Category;
import com.adarsh.personalfinancemanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByUser( User user);

    boolean existsByNameAndUser( String name, User user);

    Optional<Category> findByIdAndUser(long id, User user);

    boolean existsByNameAndUserAndIdNot(String name, User user, Long id);

}