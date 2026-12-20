
package com.matchreport.strategy;

import com.matchreport.model.Match;

public interface ReportStrategy {

    String generate(Match match);
}
