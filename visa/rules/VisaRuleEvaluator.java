package visa.rules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import visa.dto.VisaDecision;
import visa.enums.Country;
import visa.enums.PassportCountry;
import visa.enums.TravelPurpose;
import visa.enums.VisaType;

public class VisaRuleEvaluator {

    private final RuleRepository repository;

    public VisaRuleEvaluator(RuleRepository repository) {
        this.repository = repository;
    }

    public Optional<VisaDecision> evaluate(
            Country destination,
            PassportCountry passport,
            TravelPurpose purpose,
            int stayDays) {

        // ✅ 1. Domestic travel check (passport country == destination)
        if (destination.name().equals(passport.name())) {
            return Optional.of(
                new VisaDecision(
                    false,                       // visaRequired
                    VisaType.NONE,               // visaType
                    Collections.emptyList(),     // documents
                    0,                           // processing days
                    Collections.singletonList(
                        "Domestic travel – visa not required"
                    )
                )
            );
        }

        // ✅ 2. Rule-based evaluation from config
        List<VisaRule> matches = new ArrayList<>();

        for (VisaRule rule : repository.getRules()) {
            if (rule.destination == destination &&
                rule.passport == passport &&
                rule.purpose == purpose &&
                stayDays <= rule.maxStayDays) {

                matches.add(rule);
            }
        }

        // ✅ 3. No rule found
        if (matches.isEmpty()) {
            return Optional.empty();
        }

        // ✅ 4. Multiple rule conflict
        if (matches.size() > 1) {
            throw new RuntimeException("Multiple matching visa rules found");
        }

        // ✅ 5. Single matching rule → create VisaDecision
        VisaRule rule = matches.get(0);

        return Optional.of(
            new VisaDecision(
                rule.visaRequired,
                rule.visaType,
                rule.documents,
                rule.processingDays,
                Collections.emptyList()
            )
        );
    }
}
