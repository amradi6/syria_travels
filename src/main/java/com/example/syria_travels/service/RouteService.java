package com.example.syria_travels.service;

import com.example.syria_travels.model.Company;
import com.example.syria_travels.model.Route;
import com.example.syria_travels.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    public List<Company> getCompaniesByRoute(String fromCity, String toCity){

        List<Route> routes = routeRepository.findByFromCityAndToCity(fromCity, toCity);
        return routes.stream().map(Route::getCompany).distinct().collect(Collectors.toList());
    }

    public List<Route> findRoutesByCompany(Long companyId) {
        return routeRepository.findByCompanyId(companyId);
    }
}
