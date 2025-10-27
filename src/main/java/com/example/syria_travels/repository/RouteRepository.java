package com.example.syria_travels.repository;

import com.example.syria_travels.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RouteRepository extends JpaRepository<Route, Long> {

    List<Route> findByFromCityAndToCity(String fromCity,String toCity);

    List<Route> findByCompanyId(Long companyId);
}
