import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class playerLoader {
    public static List<Player> loadPlayers(String filePath){
        List<Player> players = new ArrayList<Player>();

            try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
                String line;

                br.readLine();

                while((line = br.readLine()) != null){
                    String[] values = line.split(",");
                    String Name = values[0].trim();
                    String Position = values[1].trim();
                    String College = values[2].trim();
                    int overallRank = Integer.parseInt(values[3].trim());

                    players.add(new Player(Name, Position, College, overallRank));

                }

            } catch (IOException e) {
                System.out.println("Error reading csv");
                e.printStackTrace();
            } return players;
        }

    public HashMap<Integer, Player> loadPlayersMap(String filePath) {
        List<Player> playerList = loadPlayers(filePath);

        HashMap<Integer, Player> playerMap = new HashMap<>();
        for (Player p : playerList) {
            playerMap.put(p.getRank(), p);
        }

        return playerMap;
    }

    }

