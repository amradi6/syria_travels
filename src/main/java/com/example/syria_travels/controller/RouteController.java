package com.example.syria_travels.controller;

import com.example.syria_travels.model.Company;
import com.example.syria_travels.model.Route;
import com.example.syria_travels.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping("/companies")
    public ResponseEntity<?> getCompany(@RequestParam String from, @RequestParam String to) {
        List<Company> companies = routeService.getCompaniesByRoute(from, to);
        if (companies.isEmpty()) {
            return ResponseEntity.ok("لا توجد شركات نقل لهذا المسار حاليا نرجو تفهمكم");
        }
        return ResponseEntity.ok(companies);
    }

    @GetMapping("/by-company")
    public ResponseEntity<?> getRoutesByCompany(@RequestParam Long companyId, @RequestParam String from, @RequestParam String to) {
        return ResponseEntity.ok(routeService.getTripsByCompanyGroupedByDate(companyId, from, to));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRoute(@RequestParam int totalSeats,
                                      @RequestParam Long companyId,
                                      @RequestBody Route route) {
        try {
            Route saved = routeService.createRoute(route, companyId, totalSeats);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
