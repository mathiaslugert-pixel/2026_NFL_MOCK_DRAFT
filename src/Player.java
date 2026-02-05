

public class Player {
    String Name;
    String Position;
    String College;
    int overallRank;

    public Player(String Name, String Position, String College, int overallRank){
        this.Name = Name;
        this.Position = Position;
        this.College = College;
        this.overallRank = overallRank;
    }

    public String getName() { return Name; }
    public String getPosition() { return Position; }
    public String getCollege() { return College; }
    public int getRank() { return overallRank; }



    @Override
    public String toString() {
        return overallRank + " " + Name + " (" + Position + ", " + College + ")";
    }

    }


