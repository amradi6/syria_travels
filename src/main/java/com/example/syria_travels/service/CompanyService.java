package com.example.syria_travels.service;

import com.example.syria_travels.model.Company;
import com.example.syria_travels.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    public Company addCompany(Company company) {
        if (company.getName() == null || company.getName().isEmpty()) {
            throw new IllegalArgumentException("اسم الشركة مطلوب");
        }
        return companyRepository.save(company);
    }

}
