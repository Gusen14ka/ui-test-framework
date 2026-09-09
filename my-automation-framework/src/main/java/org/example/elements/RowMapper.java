package org.example.elements;

import java.util.Map;

@FunctionalInterface
public interface RowMapper<R, C> {
    R from(Map<String, String> row, C columns);
}
