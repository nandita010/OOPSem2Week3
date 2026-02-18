package ie.atu.week1.sem2week3.controller;

import ie.atu.week1.sem2week3.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(" /calc")//this microservice only listens to requests from string calc
public class CalculatorController {//when this class is constructed we would need the instances of other classes(service)
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping(" /add")
    public ResponseEntity<Integer> add(@RequestParam int a, @RequestParam int b) {
        int result = calculatorService.add(a, b);
        return ResponseEntity.ok(result); //passes calculations to service layer
    }

    @GetMapping(" /divide")
    public ResponseEntity<?> divide(@RequestParam int a, @RequestParam int b) {

        if (b == 0) {
            return ResponseEntity.badRequest().body("Division by zero is not allowed");
        }
        int result = calculatorService.divide(a, b);
        return ResponseEntity.ok(result);
    }
}
