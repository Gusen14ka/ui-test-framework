package org.example.elements;

public enum AttributesAndDomProperties {
    ARIA_VALUENOW("aria-valuenow"),
    MIN("min"),
    MAX("max"),
    VALUE("value");

    private final String name;

    AttributesAndDomProperties(String name){
        this.name = name;
    }

    String getName(){
        return this.name;
    }
}
