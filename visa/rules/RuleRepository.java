package visa.rules;

import java.util.List;

public class RuleRepository {

    private final List<VisaRule> rules;

    public RuleRepository(List<VisaRule> rules) {
        this.rules = rules;
    }

    public List<VisaRule> getRules() {
        return rules;
    }
}
