
package com.matchreport.events;

import com.matchreport.model.MatchEvent;
import com.matchreport.model.Team;

public class Card implements MatchEvent {

    private Team team;
    private String player;
    private int minute;
    private String type;

    public Card(Team team, String player, int minute, String type) {
        this.team = team;
        this.player = player;
        this.minute = minute;
        this.type = type;
    }

    @Override
    public String describe() {
        return minute + "' - Cartão " + type
                + " para " + player
                + " (" + team.getName() + ")";
    }
}
