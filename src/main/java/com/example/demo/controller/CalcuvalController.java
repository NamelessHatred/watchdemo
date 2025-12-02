package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
@Controller
public class CalcuvalController {

    @GetMapping("/conv")
    public String conv() {
        return "conv";
    }
    @PostMapping("/calculates")
    public String calculates(
            @RequestParam double num1,
            @RequestParam String operation,
            @RequestParam String operations,
            Model model) {

        double first = switch (operation) {
            case "dol" -> num1;
            case "eur" -> num1 /0.86;
            case "rub" -> num1 / 77.37;
            default -> 0;
        };
        double sec = switch (operations) {
            case "dol" -> first;
            case "eur" -> first * 0.86;
            case "rub" -> first * 77.37;
            default -> 0;
        };
        double result = Math.round(sec * 100.0) / 100.0;
        model.addAttribute("result", result);
        return "result";
    }


}
