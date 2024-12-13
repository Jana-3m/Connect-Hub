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
class JsonFileManager {
    public static JSONArray readJsonFile(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            return new JSONArray(content);
        } catch (IOException e) {
            writeJsonFile(filePath, new JSONArray());
            return new JSONArray();
        }
    }

    public static void writeJsonFile(String filePath, JSONArray data) {
        try {
            Files.write(Paths.get(filePath), data.toString(4).getBytes());
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void addJsonEntry(String filePath, JSONObject entry) {
        JSONArray data = readJsonFile(filePath);
        data.put(entry);
        writeJsonFile(filePath, data);
    }
}