package com.example.carservice.api;

import com.example.carservice.api.dto.CarResponse;
import com.example.carservice.api.dto.CreateCarRequest;
import com.example.carservice.api.mapper.CarMapper;
import com.example.carservice.domain.Car;
import com.example.carservice.service.RegistrationService;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CarController {
    private final RegistrationService registrationService;
    private final CarMapper carMapper;

    @PostMapping(ApiPaths.CARS)
    public ResponseEntity<CarResponse> createCar(@Valid @RequestBody CreateCarRequest request) {
        Car car = registrationService.registerCar(
                request.vin(),
                request.make(),
                request.model(),
                request.year(),
                request.ownerId());
        CarResponse response = carMapper.toResponse(car);
        URI location = UriComponentsBuilder.fromPath(ApiPaths.CARS)
                .pathSegment(car.getVin())
                .build()
                .encode()
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping(ApiPaths.CAR_BY_VIN)
    public CarResponse getCar(@PathVariable String vin) {
        Car car = registrationService.getCar(vin);
        return carMapper.toResponse(car);
    }
}
