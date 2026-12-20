
package com.matchreport.service;

import com.matchreport.model.Match;
import com.matchreport.strategy.ReportStrategy;

public class ReportService {

    public String generate(Match match, ReportStrategy strategy) {
        return strategy.generate(match);
    }
}
