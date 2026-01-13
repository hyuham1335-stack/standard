package com.example.demo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateMemberRequest {

    @NotBlank
    @Size(min = 2)
    private String name;
    @Min(18)
    private int age;
}
