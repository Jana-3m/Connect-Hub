/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;

public class GetGroupSuggestions {
    private int currentUserId;
    private MemberManager memberManager;
    private GroupManager groupManager;

    public GetGroupSuggestions(int currentUserId, MemberManager memberManager, GroupManager groupManager) {
        this.currentUserId = currentUserId;
        this.memberManager = memberManager;
        this.groupManager = groupManager;
    }

    // Check if the user has already sent a join request for the group
    private boolean hasSentJoinRequest(String groupName) {
        JSONArray requests = JsonFileManager.readJsonFile("groupJoinRequests.json");

        // Loop through the join requests to check if this user has already requested to join
        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
            if (request.getInt("userId") == currentUserId && request.getString("groupName").equalsIgnoreCase(groupName)) {
                return true; // User has already sent a join request for this group
            }
        }

        return false; // No request found
    }

    public JSONArray suggestGroups() {
        JSONArray suggestionsArray = new JSONArray();
        ArrayList<Group> allGroups = groupManager.getGroupsList();

        for (Group group : allGroups) {
            int groupId = group.getGroupId();
            boolean isMember = false;
            boolean hasLeft = false;

            // Check if the user is a member of the group
            for (Member member : group.getMembers()) {
                if (member.getUser().getUserId() == currentUserId) {
                    isMember = true;
                    break;
                }
            }

            // Check if the user has left the group
            JSONArray leftUsers = memberManager.getUsersWhoLeftGroup(groupId);
            for (int i = 0; i < leftUsers.length(); i++) {
                JSONObject user = leftUsers.getJSONObject(i);
                if (user.getInt("userId") == currentUserId) {
                    hasLeft = true;
                    break;
                }
            }

            // Check if the user has already sent a join request
            if (hasSentJoinRequest(group.getName())) {
                continue; // Skip the group if the user has already sent a join request
            }

            // Add the group to suggestions if the user is neither a member, has left, nor has sent a join request
            if (!isMember && !hasLeft) {
                suggestionsArray.put(group.toJson());
            }
        }

        return suggestionsArray;
    }
}
