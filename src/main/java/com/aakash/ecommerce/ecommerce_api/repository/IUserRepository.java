package com.aakash.ecommerce.ecommerce_api.repository;

import com.aakash.ecommerce.ecommerce_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username); //Automatic Query Generation
}
