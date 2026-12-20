
package com.matchreport.strategy;

import com.matchreport.model.Match;
import com.matchreport.model.MatchEvent;

public class HtmlReportStrategy implements ReportStrategy {

    @Override
    public String generate(Match match) {

        StringBuilder report = new StringBuilder();

        report.append("<html><body>");
        report.append("<h1>Súmula da Partida</h1>");

        report.append("<h2>")
                .append(match.getHomeTeam().getName())
                .append(" vs ")
                .append(match.getAwayTeam().getName())
                .append("</h2>");

        report.append("<h3>Acontecimentos</h3><ul>");

        for (MatchEvent event : match.getEvents()) {
            report.append("<li>")
                    .append(event.describe())
                    .append("</li>");
        }

        report.append("</ul></body></html>");

        return report.toString();
    }
}
