package visa.tests;

import java.util.List;
import java.util.Optional;

import visa.dto.VisaDecision;
import visa.enums.Country;
import visa.enums.PassportCountry;
import visa.enums.TravelPurpose;
import visa.rules.RuleLoader;
import visa.rules.RuleRepository;
import visa.rules.VisaRuleEvaluator;
import visa.rules.VisaRule;

public class VisaRuleEvaluatorTest {

    public static void main(String[] args) throws Exception {

        // Load rules from config
        List<VisaRule> rules =
                RuleLoader.loadRules("resources/visa-rules.json");

        RuleRepository repository = new RuleRepository(rules);
        VisaRuleEvaluator evaluator = new VisaRuleEvaluator(repository);

        System.out.println("===== TEST CASES START =====\n");

        testDomesticTravel(evaluator);
        testValidRuleMatch(evaluator);
        testNoVisaRequired(evaluator);
        testNoRuleFound(evaluator);
        testMultipleRuleConflict(evaluator);

        System.out.println("\n===== TEST CASES END =====");
    }

    // ✅ Test 1: Passport country == Destination country
    private static void testDomesticTravel(VisaRuleEvaluator evaluator) {

        System.out.println("Test 1: Domestic Travel (No Visa Required)");

        Optional<VisaDecision> decision =
                evaluator.evaluate(
                        Country.INDIA,
                        PassportCountry.INDIA,
                        TravelPurpose.TOURISM,
                        10
                );

        printResult(decision);
    }

    // ✅ Test 2: Valid rule match
    private static void testValidRuleMatch(VisaRuleEvaluator evaluator) {

        System.out.println("\nTest 2: Valid Rule Match");

        try {
            Optional<VisaDecision> decision =
                    evaluator.evaluate(
                            Country.GERMANY,
                            PassportCountry.INDIA,
                            TravelPurpose.TOURISM,
                            30
                    );

            printResult(decision);

        } catch (RuntimeException ex) {
            System.out.println(
                    "Error: Multiple visa rules matched for this input. " +
                    "Please check configuration to avoid conflicts."
            );
        }
    }

    // ✅ Test 3: No visa required (explicit rule or logic)
    private static void testNoVisaRequired(VisaRuleEvaluator evaluator) {

        System.out.println("\nTest 3: No Visa Required (Visa-Free Case)");

        Optional<VisaDecision> decision =
                evaluator.evaluate(
                        Country.INDIA,
                        PassportCountry.INDIA,
                        TravelPurpose.BUSINESS,
                        30
                );

        if (decision.isPresent() && !decision.get().isVisaRequired()) {
            System.out.println("Result: No visa is required for this travel.");
            printResult(decision);
        } else {
            System.out.println("Unexpected result: Visa was required.");
        }
    }

    // ✅ Test 4: No rule found
    private static void testNoRuleFound(VisaRuleEvaluator evaluator) {

        System.out.println("\nTest 4: No Rule Found");

        Optional<VisaDecision> decision =
                evaluator.evaluate(
                        Country.GERMANY,
                        PassportCountry.INDIA,
                        TravelPurpose.TOURISM,
                        200
                );

        if (!decision.isPresent()) {
            System.out.println(
                    "Result: No applicable visa rule found for the given input."
            );
        } else {
            printResult(decision);
        }
    }

    // ✅ Test 5: Multiple rule conflict
    private static void testMultipleRuleConflict(VisaRuleEvaluator evaluator) {

        System.out.println("\nTest 5: Multiple Rule Conflict");

        try {
            evaluator.evaluate(
                    Country.GERMANY,
                    PassportCountry.INDIA,
                    TravelPurpose.TOURISM,
                    20
            );
            System.out.println("Unexpected result: Conflict was not detected.");

        } catch (RuntimeException ex) {
            System.out.println(
                    "Result: Multiple matching visa rules detected. " +
                    "System correctly prevented ambiguous decision."
            );
        }
    }

    // Utility method to print decision
    private static void printResult(Optional<VisaDecision> decision) {

        if (!decision.isPresent()) {
            System.out.println("Decision: EMPTY");
            return;
        }

        VisaDecision d = decision.get();

        System.out.println("Visa Required: " + d.isVisaRequired());
        System.out.println("Visa Type: " + d.getVisaType());
        System.out.println("Documents: " + d.getRequiredDocuments());
        System.out.println("Processing Days: " + d.getEstimatedProcessingDays());
        System.out.println("Warnings: " + d.getWarnings());
    }
}
