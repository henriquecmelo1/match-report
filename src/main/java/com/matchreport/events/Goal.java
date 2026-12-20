
package com.matchreport.events;

import com.matchreport.model.MatchEvent;
import com.matchreport.model.Team;

public class Goal implements MatchEvent {

    private Team team;
    private String player;
    private int minute;

    public Goal(Team team, String player, int minute) {
        this.team = team;
        this.player = player;
        this.minute = minute;
    }

    @Override
    public String describe() {
        return minute + "' - GOL! " + player
                + " (" + team.getName() + ")";
    }
}
