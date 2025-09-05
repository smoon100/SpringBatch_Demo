package com.smoon.springbatchprocessingdemo.repository;

import com.smoon.springbatchprocessingdemo.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
