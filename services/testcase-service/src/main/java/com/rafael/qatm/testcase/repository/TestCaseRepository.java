package com.rafael.qatm.testcase.repository;

import com.rafael.qatm.testcase.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestCaseRepository  extends JpaRepository<TestCase, Long> {
    
}
