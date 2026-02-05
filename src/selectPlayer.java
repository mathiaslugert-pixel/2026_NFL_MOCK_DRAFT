import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class selectPlayer {

    private Team team;
    private String[] teamNeeds;
    private HashMap<Integer, Player> players;

    public selectPlayer(Team team, String[] teamNeeds,
                        HashMap<Integer, Player> players) {
        this.team = team;
        this.teamNeeds = teamNeeds;
        this.players = players;
    }

    public static boolean isNeed(String[] needs, Player player) {
        for (String need : needs) {
            if (need.equals(player.getPosition()) || need.equals("BPA")) {
                return true;
            }
        }
        return false;
    }

    public List<Player> boardCreation() {
        List<Player> playerBoard = new ArrayList<>();

        // Adds up to 3 players that fit team needs
        for (Player p : players.values()) {
            if (isNeed(teamNeeds, p)) {
                playerBoard.add(p);
                if (playerBoard.size() == 3) break;
            }
        }

        // If none match needs, takes the best available player
        if (playerBoard.isEmpty()) {
            for (Player p : players.values()) {
                playerBoard.add(p);
                if (playerBoard.size() == 3) break;
            }
        }

        return playerBoard;
    }
}