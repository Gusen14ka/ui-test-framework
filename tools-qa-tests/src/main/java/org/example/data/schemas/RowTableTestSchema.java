package org.example.data.schemas;

import java.util.Map;

public record RowTableTestSchema(
        String firstName,
        String lastName,
        String email,
        int age,
        int salary,
        String department
) {
    public static RowTableTestSchema from(Map<String, String> row, ColumnTableTestSchema columns) {
        try {
            return new RowTableTestSchema(
                    row.get(columns.firstName()),
                    row.get(columns.lastName()),
                    row.get(columns.email()),
                    Integer.parseInt(row.get(columns.age())),
                    Integer.parseInt(row.get(columns.salary())),
                    row.get(columns.department())
            );
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Unsuccessful mapping table row: %s".formatted(row), e);
        }
    }
}
