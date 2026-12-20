
package com.matchreport.strategy;

import com.matchreport.model.Match;
import com.matchreport.model.MatchEvent;

public class TextReportStrategy implements ReportStrategy {

    @Override
    public String generate(Match match) {

        StringBuilder report = new StringBuilder();

        report.append("=== SUMULA DA PARTIDA ===\n");
        report.append(match.getHomeTeam().getName())
                .append(" vs ")
                .append(match.getAwayTeam().getName())
                .append("\n\n");

        report.append("=== ACONTECIMENTOS ===\n");

        for (MatchEvent event : match.getEvents()) {
            report.append(event.describe()).append("\n");
        }

        return report.toString();
    }
}
