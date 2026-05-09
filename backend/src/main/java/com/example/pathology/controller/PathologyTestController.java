package com.example.pathology.controller;

import com.example.pathology.entity.PathologyTest;
import com.example.pathology.service.PathologyTestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tests")
@CrossOrigin(origins = "*")
public class PathologyTestController {

    private final PathologyTestService testService;

    public PathologyTestController(PathologyTestService testService) {
        this.testService = testService;
    }

    @PostMapping
    public ResponseEntity<PathologyTest> createTest(@RequestBody PathologyTest test) {
        return ResponseEntity.ok(testService.createTest(test));
    }

    @GetMapping
    public ResponseEntity<List<PathologyTest>> getTests(@RequestParam(required = false) String name) {
        return ResponseEntity.ok(testService.searchTestsByName(name));
    }
}
