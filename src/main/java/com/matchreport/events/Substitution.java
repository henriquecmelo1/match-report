
package com.matchreport.events;

import com.matchreport.model.MatchEvent;
import com.matchreport.model.Team;

public class Substitution implements MatchEvent {

    private Team team;
    private String playerOut;
    private String playerIn;
    private int minute;

    public Substitution(
            Team team,
            String playerOut,
            String playerIn,
            int minute
    ) {
        this.team = team;
        this.playerOut = playerOut;
        this.playerIn = playerIn;
        this.minute = minute;
    }

    @Override
    public String describe() {
        return minute + "' - Substituição (" + team.getName() + "): "
                + playerOut + " saiu, "
                + playerIn + " entrou.";
    }
}
