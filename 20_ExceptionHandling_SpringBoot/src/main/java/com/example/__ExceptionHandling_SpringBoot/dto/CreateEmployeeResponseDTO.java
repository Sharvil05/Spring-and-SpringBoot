package com.example.__ExceptionHandling_SpringBoot.dto;


public class CreateEmployeeResponseDTO {

    private Long id;
    private String name;
    private String email;
    private Integer age;

    public CreateEmployeeResponseDTO(
            Long id, String name, String email, Integer age) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }
}