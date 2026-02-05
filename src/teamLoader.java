import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class teamLoader {
    public static List<Team> loadTeams(String filepath) {
        List<Team> teams = new ArrayList<Team>();
        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
            String line;

            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] Tvalues = line.split(",");
                String Tname = Tvalues[0].trim();
                String Tneeds = Tvalues[1].trim();
                String TdraftPicks = Tvalues[2].trim();


                teams.add(new Team(Tname, Tneeds, TdraftPicks));
            }

        } catch (IOException e) {
            System.out.println("Error reading csv");
            e.printStackTrace();
        }
        return teams;
    }
}
