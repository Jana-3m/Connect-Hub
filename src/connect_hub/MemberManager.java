/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import frontend.GroupFrame;
import frontend.SearchResultsFrame;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */

public class MemberManager {
    private GroupManager groupManager;
   private JFrame frame;
   private ArrayList<Group> groups;
    private Map<Integer, ArrayList<Integer>> usersWhoLeftGroups;
    // Constructor accepts GroupManager instance for group-related operations
    public MemberManager(GroupManager groupManager,JFrame frame) {
        this.groupManager = groupManager;
        groupManager.loadGroupsFromFile();
        groups=groupManager.getGroupsList();
        this.usersWhoLeftGroups = new HashMap<>();
        if(frame instanceof SearchResultsFrame)
        this.frame=(SearchResultsFrame)frame;
        else  if(frame instanceof GroupFrame)
            this.frame=(GroupFrame) frame;
    }

    // Adds a member to the group, checks if already added
    public void addMemberToGroup(Group group, Member member) {
        for (Member m : group.getMembers()) {
            if (m.getUser().getUserId() == member.getUser().getUserId()) {
                System.out.println("Error: Member already exists in the group.");
                return;
            }
        }
        group.getMembers().add(member); // Adds the new member
        System.out.println("Member " + member.getUser().getUsername() + " is added to the group.");
    }

    // Removes a member by user ID
    public void removeMemberFromGroup(Group group, int userId) {  //use name instead
        Member memberToRemove = null;
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                memberToRemove = member;
                break;
            }
        }
        if (memberToRemove != null) {
            group.getMembers().remove(memberToRemove); // Removes the member from the group
          // int groupid=group.getGroupId();
         //   ArrayList<Integer> membersID=groupManager.getAllMemberIdsByGroupId(groupid);
             //    for(int user2: membersID)
              //   {if(user2 != userId){
                     
              //   NotificationFactory.createNotification("Groupremoval", 3, userId, user2, groupid);
               //  }
               //  }
            System.out.println("Member with ID " + userId + " removed from the group.");
        } else {
            System.out.println("Error: Member not found in the group.");
        }
    }

    // Promote a member to Admin
    public void promoteToAdmin(Group group, int userId) {
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                member.setRole("Admin");
                System.out.println("Member " + member.getUser().getUsername() + " is promoted to Admin.");
                return;
            }
        }
        System.out.println("Error: Member not found.");
    }

    // Promote a member to Primary Admin (demote existing Primary Admin)
    public void promoteToPrimaryAdmin(Group group, int userId) {
        // First, demote any existing Primary Admin to Admin
        for (Member member : group.getMembers()) {
            if ("Primary Admin".equals(member.getRole())) {
                member.setRole("Admin");
            }
        }

        // Now promote the specified user to Primary Admin
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                member.setRole("Primary Admin");
                System.out.println("Member " + member.getUser().getUsername() + " is promoted to Primary Admin.");
                return;
            }
        }
        System.out.println("Error: Member not found.");
    }

    // Demote Admin to Member
    public void demoteToMember(Group group, int userId) {
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                member.setRole("Member");
                System.out.println("Admin " + member.getUser().getUsername() + " demoted to Member.");
                return;
            }
        }
        System.out.println("Error: Admin not found.");
    }

    public void leaveGroup(Group group, int userId) {
        Member leavingMember = null;

        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                leavingMember = member;
                break;
            }
        }

        if (leavingMember != null) {
            group.getMembers().remove(leavingMember);
            groupManager.saveGroupsToFile(groups);

            // Add the user ID to the list of users who left the group
            if (!usersWhoLeftGroups.containsKey(group.getGroupId())) {
                usersWhoLeftGroups.put(group.getGroupId(), new ArrayList<>());
            }
            usersWhoLeftGroups.get(group.getGroupId()).add(userId);

            System.out.println("User with ID " + userId + " left the group and won't be recommended again.");
        } else {
            System.out.println("Error: Member not found in the group.");
        }
    }

     public JSONArray getUsersWhoLeftGroup(int groupId) {
        JSONArray leftUsersArray = new JSONArray();

        if (usersWhoLeftGroups.containsKey(groupId)) {
            for (Integer userId : usersWhoLeftGroups.get(groupId)) {
                JSONObject userJson = new JSONObject();
                userJson.put("userId", userId);
                leftUsersArray.put(userJson);
            }
        }

        return leftUsersArray;
    }
    public Member getMemberById(int userId, Group group) {
    for (Member member : group.getMembers()) { 
        if (member.getUser().getUserId() == userId) { 
            return member;
        }
    }
   return null;
}
    
    
    
}
