package com.example.bookingsystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    @GetMapping
    public List<String> getBranches() {
        return List.of(
                "Canal Walk", "Cape Gate Centre", "Adderley Street", "Kenilworth Centre",
                "N1 City Mall", "Promenade Mall", "Parow Centre", "Claremont",
                "Bellville", "Table View"
        );
    }
}
