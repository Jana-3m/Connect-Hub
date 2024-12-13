/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import frontend.GroupFrame;
import frontend.SearchResultsFrame;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class GroupRequestsManager {
    private GroupManager groupManager;
    private GetMemberRole memberStatusChecker;
    private UserManager userManager;
    private JFrame frame;
    private ArrayList<Group> groups;


static int notfCounter=1;
 static ArrayList<Notification> allNotf=new ArrayList<>();
    static ArrayList<Notification> notf = new ArrayList<>();
    static NotificationManager nm = new NotificationManager(notf);
    
    public GroupRequestsManager(GroupManager groupManager, GetMemberRole memberStatusChecker, UserManager userManager,JFrame frame) {
        this.allNotf=nm.readNotifications();
        notfCounter=allNotf.size();
        
        
        

        this.groupManager = groupManager;
        groupManager.loadGroupsFromFile();
        groups=groupManager.getGroupsList();
        this.memberStatusChecker = memberStatusChecker;
        this.userManager = userManager;
       if(frame instanceof SearchResultsFrame)
        this.frame=(SearchResultsFrame)frame;
        else  if(frame instanceof GroupFrame)
            this.frame=(GroupFrame) frame;
    }

    public void sendJoinRequest(int userId, String groupName) 
    {
        JSONArray requests = JsonFileManager.readJsonFile("groupJoinRequests.json");
        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
            if (request.getInt("userId") == userId && request.getString("groupName").equalsIgnoreCase(groupName)) {
                JOptionPane.showMessageDialog(frame,"Request already exists for this group.","Error",JOptionPane.ERROR_MESSAGE);
               // System.out.println("Error: Request already exists for this group.");
                return;
            }
        }

        JSONObject newRequest = new JSONObject();
        newRequest.put("userId", userId);
        newRequest.put("groupName", groupName);
        newRequest.put("status", "Pending");

        requests.put(newRequest);
        JsonFileManager.writeJsonFile("groupJoinRequests.json", requests);
        JOptionPane.showMessageDialog(frame, "Join Request sent for group: "+groupName);
        //System.out.println("Join request sent for group: " + groupName);
    }

    
    public void cancelJoinRequest(int userId, String groupName) {
        JSONArray requests = JsonFileManager.readJsonFile("groupJoinRequests.json");
        boolean found = false;

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
            if (request.getInt("userId") == userId && request.getString("groupName").equalsIgnoreCase(groupName)) {
                requests.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            JsonFileManager.writeJsonFile("groupJoinRequests.json", requests);
            System.out.println("Join request for group " + groupName + " canceled.");
        } else {
            System.out.println("Error: No such join request found.");
        }
    }

    public void approveJoinRequest(int adminId, int userId, String groupName) {
        if (!hasAdminPrivileges(adminId, groupName)) {
            System.out.println("Error: Only admins can approve join requests.");
            return;
        }

        JSONArray requests = JsonFileManager.readJsonFile("groupJoinRequests.json");
        boolean found = false;

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
            if (request.getInt("userId") == userId && request.getString("groupName").equalsIgnoreCase(groupName)) {
                requests.remove(i);
                found = true;

                Group group = groupManager.getGroupByName(groupName);
                if (group != null) {
                    User user = userManager.getUserById(userId);
                    if (user != null) {
                        Member newMember = new Member(user, "Member");
                        group.getMembers().add(newMember);
                        groupManager.saveGroupsToFile(groups);
                        //////////////////
                    /*    System.out.println("place notification here");
                         int groupid=group.getGroupId();
            ArrayList<Integer> membersID=groupManager.getAllMemberIdsByGroupId(groupid);
                 for(int user2: membersID)
                 {if(user2 != userId){
                     System.out.println(groupid);
                     System.out.println("======");
                 NotificationFactory.createNotification("GroupAddition",notfCounter, userId, user2, groupid);
                 notfCounter++;
                 //////////////////////////////////////////   */
                 }
                 }
                        JOptionPane.showMessageDialog(frame,"Join request approved and user added to the group.");
                        NotificationFactory.createNotification("GroupActivity",notfCounter,adminId , user.getUserId(), group.getGroupId());
                        nm.saveNotification();
                    } else {
                        System.out.println("Error: User not found.");
                    }
                // else {
                 //   System.out.println("Error: Group not found.");
               // }
                break;
            }
        

        if (found) {
            JsonFileManager.writeJsonFile("groupJoinRequests.json", requests);
        } else {
            JOptionPane.showMessageDialog(frame, "Request already accepted!","Error",JOptionPane.ERROR_MESSAGE);
           // System.out.println("Error: No such join request found.");
        }
    }

    public void denyJoinRequest(int adminId, int userId, String groupName) {
        if (!hasAdminPrivileges(adminId, groupName)) {
            System.out.println("Error: Only admins can deny join requests.");
            return;
        }

        JSONArray requests = JsonFileManager.readJsonFile("groupJoinRequests.json");
        boolean found = false;

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
            if (request.getInt("userId") == userId && request.getString("groupName").equalsIgnoreCase(groupName)) {
                requests.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            JsonFileManager.writeJsonFile("groupJoinRequests.json", requests);
            System.out.println("Join request for group " + groupName + " denied.");
        } else {
            System.out.println("Error: No such join request found.");
        }
    }

    public JSONArray getJoinRequests(String groupName) {
    JSONArray allRequests = JsonFileManager.readJsonFile("groupJoinRequests.json");
    JSONArray groupRequests = new JSONArray();

    for (int i = 0; i < allRequests.length(); i++) {
        JSONObject request = allRequests.getJSONObject(i);
        if (request.getString("groupName").equalsIgnoreCase(groupName)) {
            groupRequests.put(request);
        }
    }
    return groupRequests;
}
    
    
    

    public boolean hasAdminPrivileges(int userId, String groupName) {
        Group group = groupManager.getGroupByName(groupName);
        if (group != null) {
            String status = memberStatusChecker.getStatus(group, userId);
            return "Admin".equals(status) || "Primary Admin".equals(status);
        }
        return false;
    }
}
