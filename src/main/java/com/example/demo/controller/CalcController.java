package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class CalcController {




        @GetMapping("/calc")
        public String calc() {
            return "calc";
        }

        @PostMapping("/calculate")
        public String calculate(
                @RequestParam double n1,
                @RequestParam double n2,
                @RequestParam String operation,
                Model model) {

            double result = switch (operation) {
                case "dobav" -> n1 + n2;
                case "minus" -> n1 - n2;
                case "umnoj" -> n1 * n2;
                case "deli" -> n1 / n2;
                default -> 0;
            };

            model.addAttribute("result", result);
            return "result";
        }




}
