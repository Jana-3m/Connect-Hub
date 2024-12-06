/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class FileManager {
    // Read JSON file and return a JSONArray
    public static JSONArray readJsonFile(String filePath) {
        try {
            // Read the file's content
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            return new JSONArray(content);
        } catch (IOException e) {
            // If the file is not found, create a new empty file
            System.out.println("File not found: " + filePath + ". Creating a new file...");
            writeJsonFile(filePath, new JSONArray()); // Initialize as an empty array
             return new JSONArray(); // Return an empty JSON array
        }
    }
    
    // Write a JSONArray to a JSON file
    public static void writeJsonFile(String filePath, JSONArray data) {
        try {
            Files.write(Paths.get(filePath), data.toString(4).getBytes()); // Indent JSON for readability
            } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
    
    // Add an entry to a JSON file
    public static void addJsonEntry(String filePath, JSONObject entry) {
        JSONArray data = readJsonFile(filePath); // Read existing entries
        data.put(entry); // Add the new entry
        writeJsonFile(filePath, data); // Write updated data back to the file
    }
    
    // Remove an entry from a JSON file
    public static void removeJsonEntry(String filePath, JSONObject entry) {
        JSONArray data = readJsonFile(filePath); // Read existing entries
        for (int i = 0; i < data.length(); i++) {
            if (data.getJSONObject(i).similar(entry)) { // Compare entries
                data.remove(i); // Remove the matching entry
                break;
            }
        }
        writeJsonFile(filePath, data); // Write updated data back to the file
    }
    
    
    
}
