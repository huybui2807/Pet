package com.example.pet.repository;

import com.example.pet.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface ProductRepository extends JpaRepository<Products, Integer>{
    boolean existsById(int id);

    Optional<Products> findById(int id);

    Products findByName(String name);

    List<Products> findByproduct_idIn (List<Integer> ids);




}
