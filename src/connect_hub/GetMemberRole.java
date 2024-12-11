/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */
public class GetMemberRole {

    // Method to get the status of the member (Primary Admin, Admin, Member)
    public String getStatus(Groups group, int userId) {
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                return member.getRole();  // Return the status (Primary Admin, Admin, Member)
            }
        }
        return "Not Found";  // If user is not found in the group
    }
}