package com.example.syria_travels.service;

import com.example.syria_travels.model.Company;
import com.example.syria_travels.model.Route;
import com.example.syria_travels.model.Seat;
import com.example.syria_travels.model.SeatType;
import com.example.syria_travels.repository.CompanyRepository;
import com.example.syria_travels.repository.RouteRepository;
import com.example.syria_travels.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private final CompanyRepository companyRepository;

    @Autowired
    private SeatRepository seatRepository;

    public Route createRoute(Route route,long companyId, int totalSeats) {
        Company company=companyRepository.findById(companyId).
                orElseThrow(() -> new IllegalArgumentException("\"لم يتم العثور على الشركة بالرقم: \" + companyId"));
        route.setCompany(company);
        Route saveRout = routeRepository.save(route);
        for (int i = 1; i <= totalSeats; i++) {
            Seat seat = new Seat();
            seat.setSeatNumber(i);
            seat.setRoute(route);
            seat.setType((i % 3 == 0) ? SeatType.SINGLE : SeatType.DOUBLE);
            seatRepository.save(seat);
        }
        return saveRout;
    }

    public List<Company> getCompaniesByRoute(String fromCity, String toCity) {

        List<Route> routes = routeRepository.findByFromCityAndToCity(fromCity, toCity);
        return routes.stream().map(Route::getCompany).distinct().collect(Collectors.toList());
    }

    public Map<LocalDate, List<Route>> getTripsByCompanyGroupedByDate(
            Long companyId, String fromCity, String toCity
    ) {
        List<Route> routes = routeRepository.findByFromCityAndToCity(fromCity, toCity).
                stream().
                filter(route -> route.getCompany().getId().equals(companyId)).
                sorted(Comparator.comparing(Route::getDate).thenComparing(Route::getDepartureTime)).
                toList();
        return routes.stream().collect(Collectors.groupingBy(Route::getDate, LinkedHashMap::new, Collectors.toList()));
    }
}
