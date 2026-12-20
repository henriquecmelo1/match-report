
import com.matchreport.model.Match;
import com.matchreport.model.Team;

public class Main {

    public static void main(String[] args) {

        Team home = new Team("Santa Cruz");
        Team away = new Team("Sport");

        Match match = new Match(home, away);

        System.out.println(
                match.getHomeTeam().getName()
                        + " vs "
                        + match.getAwayTeam().getName()
        );
    }
}
