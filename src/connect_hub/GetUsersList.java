/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class GetUsersList {

    private final String usersFilePath = "Users.json";

    public ArrayList<User> loadUsersList() {
        ArrayList<User> usersList = new ArrayList<>();

        try {
            // Check if file exists and is not empty
            File file = new File(usersFilePath);
            if (!file.exists() || file.length() == 0) {
                System.out.println("file is empty");
                User.setCount(0);
                return usersList; // Return an empty list if the file is empty
            }

            // Read the file content into a string
            String content = new String(Files.readAllBytes(Paths.get(usersFilePath)));
            JSONArray usersArray = new JSONArray(content);

            // Parse each user in the JSON array
            for (int i = 0; i < usersArray.length(); i++) {
                JSONObject userJson = usersArray.getJSONObject(i);

                // Extract fields
                String email = userJson.optString("email", "");
                String username = userJson.optString("username", "");
                String password = userJson.optString("password", "");
                LocalDate dateOfBirth = LocalDate.parse(userJson.optString("dateOfBirth", "2000-01-01"));
                String status = userJson.optString("status", "offline");

                // Create User using constructor
                User user = new User(email, username, password, dateOfBirth, status);

                usersList.add(user);
            }

            // Set count to the last user ID in the list
            if (!usersList.isEmpty()) {
                User.setCount(usersList.get(usersList.size() - 1).getUserId());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return usersList;
    }
}
