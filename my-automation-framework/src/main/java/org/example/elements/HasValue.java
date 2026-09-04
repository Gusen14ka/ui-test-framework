package org.example.elements;

public interface HasValue<T> extends Readable<T> {
    void setValue(T value);
}
