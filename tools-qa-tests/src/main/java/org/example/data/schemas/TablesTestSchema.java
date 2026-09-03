package org.example.data.schemas;

import java.util.List;

public record TablesTestSchema(
        ColumnTableTestSchema columns,
        List<RowTableTestSchema> rows
) { }
