package web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import web.service.CarService;

@Controller
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String showCars(@RequestParam(name = "count", required = false) String count, ModelMap model) {
        model.addAttribute("cars", carService.getCars(parseCount(count)));
        return "cars";
    }

    private int parseCount(String count) {
        if (count == null) {
            return Integer.MAX_VALUE;
        }
        try {
            int value = Integer.parseInt(count);
            if (value >= 0) {
                return value;
            }
        } catch (NumberFormatException ignored) {
            // falls through to 400
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid count");
    }
}
