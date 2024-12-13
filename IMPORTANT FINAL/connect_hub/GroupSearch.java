/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class GroupSearch {
    
    private GroupManager groupManager;
    private ArrayList<Group> groups;
    private  ArrayList<Group> searchResults;
    
    
    public GroupSearch(GroupManager gManager)
    {
     this.groupManager=gManager;
     groupManager.loadGroupsFromFile();
     this.groups=groupManager.getGroupsList();
     searchResults=new ArrayList<>();
     
    }
    
    public ArrayList<Group> search(String groupName)
    {
      for(int i=0 ; i<groups.size() ; i++)
      {
          if(groupName.equalsIgnoreCase(groups.get(i).getName()))  //comparing with stored group names
              searchResults.add(groups.get(i));    
      }
          return searchResults;
     }
    
    
}


