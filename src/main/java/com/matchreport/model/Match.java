package com.matchreport.model;
import java.util.ArrayList;
import java.util.List;

public class Match {
    private Team homeTeam;
    private Team awayTeam;

    private List<MatchEvent> events = new ArrayList<>();

    public Match(Team homeTeam, Team awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
    }

    public void addEvent(MatchEvent event) {
        events.add(event);
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public List<MatchEvent> getEvents() {
        return events;
    }
}
