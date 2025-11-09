package com.securin.converters;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;

public class XMLJSONConverterImpl implements XMLJSONConverterI {

    @Override
    public void convertJSONtoXML(File inputFile, File outputFile) throws IOException {
        FileReader fr = new FileReader(inputFile);
        JSONTokener tokener = new JSONTokener(fr);
        Object root = tokener.nextValue();
        fr.close();

        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");

        if (root instanceof JSONObject) {
            JSONObject obj = (JSONObject) root;
            convertJSONObject(obj, sb, false, null);
        } else if (root instanceof JSONArray) {
            JSONArray arr = (JSONArray) root;
            convertJSONArray(arr, sb, false, null);
        } else {
            throw new IOException("Top-level JSON must be object or array.");
        }

        FileWriter fw = new FileWriter(outputFile);
        fw.write(sb.toString());
        fw.close();
    }

    private void convertJSONObject(JSONObject obj, StringBuilder sb, boolean named, String name) {
        startElement(sb, "object", named, name, false);
        Iterator<?> keys = obj.keys();
        while (keys.hasNext()) {
            String key = (String) keys.next();
            Object val = obj.opt(key);
            convertValue(val, sb, true, key);
        }
        endElement(sb, "object");
    }

    private void convertJSONArray(JSONArray arr, StringBuilder sb, boolean named, String name) {
        startElement(sb, "array", named, name, false);
        for (int i = 0; i < arr.length(); ++i) {
            Object val = arr.opt(i);
            convertValue(val, sb, false, null);
        }
        endElement(sb, "array");
    }

    private void convertValue(Object val, StringBuilder sb, boolean named, String name) {
        if (val == null || val.equals(org.json.JSONObject.NULL)) {
            startElement(sb, "null", named, name, true);
        } else if (val instanceof JSONObject) {
            convertJSONObject((JSONObject) val, sb, named, name);
        } else if (val instanceof JSONArray) {
            convertJSONArray((JSONArray) val, sb, named, name);
        } else if (val instanceof Number) {
            startElement(sb, "number", named, name, false);
            sb.append(escapeXml(val.toString()));
            endElement(sb, "number");
        } else if (val instanceof Boolean) {
            startElement(sb, "boolean", named, name, false);
            sb.append(val.toString());
            endElement(sb, "boolean");
        } else {
            startElement(sb, "string", named, name, false);
            sb.append(escapeXml(val.toString()));
            endElement(sb, "string");
        }
    }

    private void startElement(StringBuilder sb, String tag, boolean named, String name, boolean selfClosing) {
        sb.append("<").append(tag);
        if (named && name != null) {
            sb.append(" name=\"").append(escapeXmlAttr(name)).append("\"");
        }
        if (selfClosing) {
            sb.append("/>\n");
        } else {
            sb.append(">");
        }
    }

    private void endElement(StringBuilder sb, String tag) {
        sb.append("</").append(tag).append(">\n");
    }

    private String escapeXml(String s) {
        if (s == null) return "";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': out.append("&amp;"); break;
                case '<': out.append("&lt;"); break;
                case '>': out.append("&gt;"); break;
                default: out.append(c);
            }
        }
        return out.toString();
    }

    private String escapeXmlAttr(String s) {
        if (s == null) return "";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': out.append("&amp;"); break;
                case '<': out.append("&lt;"); break;
                case '>': out.append("&gt;"); break;
                case '\"': out.append("&quot;"); break;
                case '\'': out.append("&apos;"); break;
                default: out.append(c);
            }
        }
        return out.toString();
    }
}
