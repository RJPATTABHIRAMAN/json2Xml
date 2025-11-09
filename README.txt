============================================================
README - JSON to XML Converter (Assessment - 1)
============================================================

1. Project Title
----------------
JSON to XML Converter

2. Introduction
---------------
This project implements a command-line Java program that converts 
JSON files into XML format following the rules described in the 
assignment specification. It supports all JSON data types 
(number, string, boolean, array, object, and null) and ensures 
that valid XML output is produced. 

The project includes a simple factory pattern, an interface for 
conversion, and a main class to provide a clean and modular design.

3. Directory Structure
----------------------
JSON_XML/
│
├── src/
│   └── com/securin/converters/
│       ├── Main.java
│       ├── ConverterFactory.java
│       ├── XMLJSONConverterI.java
│       └── XMLJSONConverterImpl.java
│
├── lib/
│   └── json-20240303.jar      ← JSON parsing library (org.json)
│
├── examples/
│   ├── sample_input.json
│   └── sample_output.xml
│
├── build/                     ← Compiled .class files will appear here
├── README.txt                 ← This file
└── build.ps1 / build.bat      ← Optional build scripts

4. Build Instructions
---------------------
Required Java Version: Java 7 or above

**For PowerShell (Windows 10/11)**

Step 1: Download JSON library
    Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar" -OutFile "lib\json-20240303.jar"

Step 2: Compile all Java files
    $javaFiles = Get-ChildItem -Path src\com\securin\converters -Filter *.java -Recurse | ForEach-Object { $_.FullName }
    javac -cp "lib\json-20240303.jar" -d build $javaFiles

Step 3: Verify compilation
    Get-ChildItem -Path build\com\securin\converters -Filter *.class -Recurse

**For Command Prompt (cmd.exe)**

    javac -cp "lib\json-20240303.jar" -d build src\com\securin\converters\*.java

5. Run Instructions
-------------------
Once compiled successfully, run the converter using:

    java -cp "build;lib\json-20240303.jar" com.securin.converters.Main examples\sample_input.json examples\sample_output.xml

Expected output:
    ✅ Conversion completed: ...\examples\sample_output.xml

6. Dependencies
---------------
External Library Used:
    - org.json (JSON Java library)
      Version: 20240303
      Source: https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar

7. Notes & Design Summary
-------------------------
• The program follows a clean interface-based design.
• The `XMLJSONConverterI` interface defines the conversion method.
• The `XMLJSONConverterImpl` class performs recursive conversion.
• The `ConverterFactory` class follows the Factory Pattern.
• The `Main` class provides the command-line interface.
• Null values are represented with self-closing `<null/>` tags.
• Arrays and objects are recursively traversed and converted.

Example:
Input JSON:
{
  "name": "amin",
  "age": 25,
  "skills": ["Java","C++"],
  "misc": null
}

Output XML:
<?xml version="1.0" encoding="UTF-8"?>
<object>
  <string name="name">amin</string>
  <number name="age">25</number>
  <array name="skills">
    <string>Java</string>
    <string>C++</string>
  </array>
  <null name="misc"/>
</object>

============================================================
End of README
============================================================
