package com.example.carservice.api.mapper;

import com.example.carservice.api.dto.CarResponse;
import com.example.carservice.domain.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {
    public CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getVin(),
                car.getMake(),
                car.getModel(),
                car.getYear(),
                car.getOwner().getId());
    }
}
