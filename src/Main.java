import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        playerLoader playerLoader = new playerLoader();
        teamLoader teamLoader = new teamLoader();

        HashMap<Integer, Player> players = playerLoader.loadPlayersMap("src/players(Sheet1).csv");
        List<Team> teams = teamLoader.loadTeams("src/teams(Sheet1).csv");

        Random random = new Random();
        String[] round1Board = new String[33];

        for (Team tm : teams) {
            int[] pickLoader = tm.pickArray();
            for (int i = 0; i < pickLoader.length; i++) {
                int p = pickLoader[i];
                round1Board[p] = tm.Name;

            }
        }

        for (int j = 1; j < round1Board.length; j++) {
            for (Team t : teams) {
                if (round1Board[j].equals(t.Name)) {


                    selectPlayer selector =
                            new selectPlayer(t, t.NeedsByPosition(), players);

                    List<Player> board = selector.boardCreation();

                    // Count non-null players
                    int count = 0;
                    for (Player p : board) {
                        if (p != null) count++;
                    }

                    // Random pick from valid players

                    Player pick = board.get(random.nextInt(count));

                    players.remove(pick.overallRank);

                    System.out.println(
                            t.getName() + " select " + pick.getName() + " (" + pick.getPosition() + ", " + pick.getCollege() + ")"
                    );
                }
            }
        }
    }
}