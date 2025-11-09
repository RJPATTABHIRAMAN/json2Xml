package com.securin.converters;

public class ConverterFactory {
    public static XMLJSONConverterI createXMLJSONConverter() {
        return new XMLJSONConverterImpl();
    }
}
