package com.example.form.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class StudentRequest {

    private String firstName;
    private String lastName;
    private String email;
    private Integer age;
    private String course;
}
