package com.bitnbyte.bitnbyte.repository;

import com.bitnbyte.bitnbyte.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface categoryRepository extends JpaRepository<Category,Long>
{

}
