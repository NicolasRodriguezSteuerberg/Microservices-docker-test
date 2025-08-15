package com.docker.service_test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("test")
public class TestController {
    @Autowired
    private ITestRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    TestResponse addTest(@RequestBody String message) {
        TestEntity test = repository.save(TestEntity.builder()
                .title(message)
                .build()
        );
        return new TestResponse(
                test.getId(),
                test.getTitle()
        );
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<TestResponse> getTest() {
        return repository.findAll()
                .stream()
                .map(testEntity -> new TestResponse(testEntity.getId(), testEntity.getTitle()))
                .toList();
    }

}
