package com.example.pet.repository;
import com.example.pet.entity.Carts;
import com.example.pet.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Carts, Integer> {

    Carts findByUser_id(Integer userId);

    List<Products> findByproduct_idIn (List<Integer> ids);





}