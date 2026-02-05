import java.util.HashMap;
import java.util.List;

public class Team {
    String Name;
    String teamNeeds;
    String draftPicks;


    public Team(String Name, String teamNeeds, String draftPicks){
        this.Name = Name;
        this.teamNeeds = teamNeeds;
        this.draftPicks = draftPicks;
    }
    public String getName(){return Name;}
    public String getTeamNeeds(){return teamNeeds;}

    @Override

    public String toString(){
        return "Team Name : " + Name + " Needs: " + teamNeeds;
    }

    public String[] NeedsByPosition(){
        String[] needs = teamNeeds.split(" ");
        return needs;
    }

    // converting picks from csv file to Integers
    public int[] pickArray(){
        int[] picks = new int[10];
        String[] picksAsString = draftPicks.split(" ");
        for(int i = 0; i < picksAsString.length; i++){
            String s = picksAsString[i];
            if(!s.equals("NA")) {
                picks[i] = Integer.parseInt(s);
            }
        }
        return picks;
    }

}
