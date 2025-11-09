package com.securin.converters;

import java.io.File;

public class Main {
    private static final String USAGE = "Usage: java -cp \"build;lib\\json-20240303.jar\" com.securin.converters.Main <input.json> <output.xml>";

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println(USAGE);
            return;
        }

        try {
            File input = new File(args[0]);
            File output = new File(args[1]);

            XMLJSONConverterI converter = ConverterFactory.createXMLJSONConverter();
            converter.convertJSONtoXML(input, output);

            System.out.println("✅ Conversion completed: " + output.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
