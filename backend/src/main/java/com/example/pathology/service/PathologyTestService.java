package com.example.pathology.service;

import com.example.pathology.entity.PathologyTest;
import com.example.pathology.repository.PathologyTestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PathologyTestService {

    private final PathologyTestRepository testRepository;

    public PathologyTestService(PathologyTestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public PathologyTest createTest(@org.springframework.lang.NonNull PathologyTest test) {
        return testRepository.save(test);
    }

    public List<PathologyTest> getAllTests() {
        return testRepository.findAll();
    }

    public List<PathologyTest> searchTestsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return getAllTests();
        }
        return testRepository.findByNameContainingIgnoreCase(name);
    }
    
    public PathologyTest getTestById(@org.springframework.lang.NonNull Long id) {
        return testRepository.findById(id).orElseThrow(() -> new RuntimeException("Test not found"));
    }
}
