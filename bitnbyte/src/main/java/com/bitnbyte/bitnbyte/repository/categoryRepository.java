package com.bitnbyte.bitnbyte.repository;

import com.bitnbyte.bitnbyte.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface categoryRepository extends JpaRepository<Category,Long>
{
   Optional findByName(String categoryName);
    //Long findById(Category );
}
