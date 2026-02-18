package ie.atu.week1.sem2week3.sportscontroller;

import ie.atu.week1.sem2week3.service.CalculatorService;
import ie.atu.week1.sem2week3.sportsservice.SportsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(" /sport")

public class SportsController { //when this class is constructed we would need the instances of other classes(service)
        private final SportsService sportsService;

        public SportsController(SportsService sportsService) {
            this.sportsService = sportsService;
        }
        @GetMapping(" /sports")
    public ResponseEntity<> getAllSports() {

            @PathVariable 
        }

    }
/*
*     @GetMapping(" /add")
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
*
*
*
* */

