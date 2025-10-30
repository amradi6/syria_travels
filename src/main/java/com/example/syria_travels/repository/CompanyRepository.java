package com.example.syria_travels.repository;

import com.example.syria_travels.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
