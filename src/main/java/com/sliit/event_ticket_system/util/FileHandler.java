package com.sliit.event_ticket_system.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    // Text file ekakata aluth line ekak ekathu kirima (Append)
    public static void appendToFile(String fileName, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error writing to file (" + fileName + "): " + e.getMessage());
        }
    }

    // Text file ekaka thiyena okkoma lines kiyawima (Read)
    public static List<String> readFromFile(String fileName) {
        List<String> lines = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            return lines;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file (" + fileName + "): " + e.getMessage());
        }
        return lines;
    }

    // Text file ekakata okkoma lines ayeth liyanna (Update / Delete walata)
    public static void overwriteFile(String fileName, List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error overwriting file (" + fileName + "): " + e.getMessage());
        }
    }
}