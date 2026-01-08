package visa;

import java.util.*;
import visa.enums.*;
import visa.rules.*;
import visa.dto.VisaDecision;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Destination Country:");
        Country destination = Country.valueOf(sc.nextLine().trim().toUpperCase());

        System.out.println("Enter Passport Country:");
        PassportCountry passport = PassportCountry.valueOf(sc.nextLine().trim().toUpperCase());

        System.out.println("Enter Travel Purpose:");
        TravelPurpose purpose = TravelPurpose.valueOf(sc.nextLine().trim().toUpperCase());

        System.out.println("Enter Stay Duration (days):");
        int stayDays = Integer.parseInt(sc.nextLine().trim());

        List<VisaRule> rules =
                RuleLoader.loadRules("resources/visa-rules.json");

        VisaRuleEvaluator evaluator =
                new VisaRuleEvaluator(new RuleRepository(rules));

        Optional<VisaDecision> decision =
                evaluator.evaluate(destination, passport, purpose, stayDays);

        if (decision.isPresent()) {
            VisaDecision d = decision.get();
            System.out.println("\n--- VISA DECISION ---");
            System.out.println("Visa Required: " + d.isVisaRequired());
            System.out.println("Visa Type: " + d.getVisaType());
            System.out.println("Documents: " + d.getRequiredDocuments());
            System.out.println("Processing Days: " + d.getEstimatedProcessingDays());
        } else {
            System.out.println("No applicable visa rule found.");
        }

        sc.close();
    }
}
