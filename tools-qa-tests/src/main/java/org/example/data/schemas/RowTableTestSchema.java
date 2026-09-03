package org.example.data.schemas;

public record RowTableTestSchema(
        String firstName,
        String lastName,
        String email,
        int age,
        int salary,
        String department
) { }
