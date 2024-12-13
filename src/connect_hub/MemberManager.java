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

/**
 *
 * @author Kimo Store
 */

public class MemberManager {
    private GroupManager groupManager;
   private JFrame frame;
   private ArrayList<Group> groups;
    // Constructor accepts GroupManager instance for group-related operations
   
    public MemberManager(GroupManager groupManager,JFrame frame) {
        this.groupManager = groupManager;
        groupManager.loadGroupsFromFile();
        groups=groupManager.getGroupsList();
        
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
    public ArrayList<Group> removeMemberFromGroup(Group group, int userId,int index) {  //use name instead
        Member memberToRemove = null;
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                memberToRemove = member;
                break;
            }
        }
        if (memberToRemove != null) {
          //  group.getMembers().remove(memberToRemove); // Removes the member from the group
         ArrayList<Member> members= groups.get(group.getGroupId()-1).getMembers();
         
        members.remove(index);  //found the object to be removed or not?
          groups.get(group.getGroupId()-1).setMembers(members);
            System.out.println("members number b3d el remove "+members.size());
          System.out.println("id el removed: "+memberToRemove.getUser().getUserId());
           
             JOptionPane.showMessageDialog(frame, "Member is removed from this group");
             return groups;
        } else {
            System.out.println("Error: Member not found in the group.");
            return null;
        }
    }

    // Promote a member to Admin
    public void promoteToAdmin(Group group, int userId,int index) {
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                //member.setRole("Admin");
               Member newAdmin= groups.get(group.getGroupId()-1).getMembers().get(index);
               newAdmin.setRole("Admin");
              groups.get(group.getGroupId()-1).getMembers().get(index).setRole("Admin");
              
            String role=groups.get(group.getGroupId()-1).getMembers().get(index).getRole();
                 System.out.println(" el role el gdyd "+role);
                 groupManager.saveGroupsToFile(groups);
                System.out.println("Member " + member.getUser().getUsername() + " is promoted to Admin.");
                return;
            }
        }
        System.out.println("Error: Member not found.");
    }

    // Promote a member to Primary Admin (demote existing Primary Admin)
    public void promoteToPrimaryAdmin(Group group, int userId,int index) {
        // First, demote any existing Primary Admin to Admin
        for (int i=0; i<group.getMembers().size(); i++) {
            Member m=group.getMembers().get(i);            
            if ("Primary Admin".equals(m.getRole())) {          //searching for primary admin
                 groups.get(group.getGroupId()-1).getMembers().get(i).setRole("Admin");
                 groupManager.saveGroupsToFile(groups);
               // member.setRole("Admin");
            }
        }

        // Now promote the specified user to Primary Admin
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                //member.setRole("Primary Admin");
                groups.get(group.getGroupId()-1).getMembers().get(index).setRole("Primary Admin");
                groupManager.saveGroupsToFile(groups);
                JOptionPane.showMessageDialog(frame,"Member " + member.getUser().getUsername() + " is promoted to Primary Admin." );
                //System.out.println("Member " + member.getUser().getUsername() + " is promoted to Primary Admin.");
                return;
            }
        }
        System.out.println("Error: Member not found.");
    }

    // Demote Admin to Member
    public void demoteToMember(Group group, int userId,int index) {
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                groups.get(group.getGroupId()-1).getMembers().get(index).setRole("Member");
                groupManager.saveGroupsToFile(groups);
               // System.out.println("Admin " + member.getUser().getUsername() + " demoted to Member.");
               JOptionPane.showMessageDialog(frame,"Admin " + member.getUser().getUsername() + " demoted to Member" );
                return;
            }
        }
        System.out.println("Error: Admin not found.");
    }

    // Member leaves the group
    public void leaveGroup(Group group, int userId,int index) {
        Member leavingMember = null;
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                leavingMember = member;
                break;
            }
        }

        if (leavingMember != null) {
            leavingMember.setRole("Left");
            //ArrayList<Member> m=groups.get(group.getGroupId()-1).getMembers();
            //m.remove(leavingMember);
            System.out.println("leaving member: "+leavingMember.getUser().getUsername());
            
           ArrayList<Member> members=groups.get(group.getGroupId()-1).getMembers(); 
        
        members.remove(index);   //remove the member from the list ?><

          groups.get(group.getGroupId()-1).setMembers(members);  //set the new members list
          
           System.out.println("members number b3d leave "+members.size()+"found ");
           
            groupManager.saveGroupsToFile(groups);
            JOptionPane.showMessageDialog(frame,"Left group successfully and will not be recommended again");
            //System.out.println("User with ID " + userId + " left the group and will not be recommended again.");
        } else {
             JOptionPane.showMessageDialog(frame,"Not a member of this group already!","Error",JOptionPane.ERROR_MESSAGE);
            //System.out.println("Error: Member not found in the group.");
        }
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
