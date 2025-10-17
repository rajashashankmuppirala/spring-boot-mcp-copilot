---
name: spring-boot-coding
description: "Generate Spring Boot code with tests"
args:
  - name: feature
    required: true
  - name: package
    required: false
---
Implement **{{feature}}** using controller → service → repository.
- DTOs at boundaries, Bean Validation.
- JUnit5 tests (unit + slice where useful).
- Use package `{{package|com.example.demo}}` if provided.
