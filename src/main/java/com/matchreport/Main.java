
import com.matchreport.model.Match;
import com.matchreport.model.Team;
import com.matchreport.events.Goal;
import com.matchreport.events.Card;
import com.matchreport.events.Substitution;
import com.matchreport.service.ReportService;
import com.matchreport.strategy.TextReportStrategy;
import com.matchreport.strategy.HtmlReportStrategy;

public class Main {

    public static void main(String[] args) {

        Team home = new Team("Santa Cruz");
        Team away = new Team("Sport");

        Match match = new Match(home, away);

        match.addEvent(new Goal(home, "Jogador 9", 15));
        match.addEvent(new Card(away, "Jogador 5", 23, "amarelo"));
        match.addEvent(new Substitution(home, "Jogador 8", "Jogador 15", 60));

        ReportService reportService = new ReportService();

        // Gerando relatório TXT
        String textReport = reportService.generate(
                match,
                new TextReportStrategy()
        );

        System.out.println(textReport);

        // Gerando relatório HTML
        String htmlReport = reportService.generate(
                match,
                new HtmlReportStrategy()
        );

        System.out.println(htmlReport);
    }
}
