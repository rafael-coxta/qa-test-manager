package com.rafael.qatm.testcase.service;

import com.rafael.qatm.testcase.dto.CreateTestCaseRequest;
import com.rafael.qatm.testcase.model.TestCase;
import com.rafael.qatm.testcase.repository.TestCaseRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TestCaseService {
    
    private final TestCaseRepository repository;

    public TestCaseService(TestCaseRepository repository) {
        this.repository = repository;
    }

    public List<TestCase> findAll() {
        return repository.findAll();
    }

    public TestCase create(CreateTestCaseRequest request) {
        TestCase testCase = new TestCase(request.title(), request.description());
        return repository.save(testCase);
    }

    public TestCase findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Test case not found" + id));
    }

    public void delete(Long id) {
        TestCase testCase = findById(id);
        repository.delete(testCase);
    }
}
