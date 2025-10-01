package com.project;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonUtility {
    private static final String JSON_FILE_PATH = "persons.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    
    // Read all persons from JSON file
    public static List<Person> readPersonsFromFile() {
        List<Person> persons = new ArrayList<>();
        
        try (FileReader fileReader = new FileReader(JSON_FILE_PATH)) {
            Type listType = new TypeToken<List<Person>>(){}.getType();
            persons = gson.fromJson(fileReader, listType);
            
            if (persons == null) {
                persons = new ArrayList<>();
            }
        } catch (FileNotFoundException e) {
            System.out.println("JSON file not found. Creating new file...");
            // Create empty file if it doesn't exist
            writePersonsToFile(new ArrayList<>());
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + e.getMessage());
        }
        
        return persons;
    }
    
    // Write all persons to JSON file
    public static void writePersonsToFile(List<Person> persons) {
        try (FileWriter fileWriter = new FileWriter(JSON_FILE_PATH)) {
            gson.toJson(persons, fileWriter);
            System.out.println("Data successfully written to " + JSON_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error writing to JSON file: " + e.getMessage());
        }
    }
    
    // Get next available ID
    public static int getNextId(List<Person> persons) {
        int maxId = 0;
        for (Person person : persons) {
            if (person.getId() > maxId) {
                maxId = person.getId();
            }
        }
        return maxId + 1;
    }
    
    // Find person by ID
    public static Person findPersonById(List<Person> persons, int id) {
        for (Person person : persons) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }
    
    // Find index of person by ID
    public static int findPersonIndexById(List<Person> persons, int id) {
        for (int i = 0; i < persons.size(); i++) {
            if (persons.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
} 