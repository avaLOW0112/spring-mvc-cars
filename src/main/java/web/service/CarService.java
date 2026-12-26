package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.List;

@Service
public class CarService {
    private final List<Car> cars = List.of(
            new Car("BMW", "X5", 2020),
            new Car("Audi", "A6", 2019),
            new Car("Kia", "Rio", 2021),
            new Car("Toyota", "Camry", 2022),
            new Car("Hyundai", "Sonata", 2023)
    );

    public List<Car> getCars(int count) {
        return cars.stream().limit(count).toList();
    }
}
