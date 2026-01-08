package visa.dto;

import java.util.Collections;
import java.util.List;
import visa.enums.*;

public final class VisaDecision {

    private final boolean visaRequired;
    private final VisaType visaType;
    private final List<DocumentType> requiredDocuments;
    private final int estimatedProcessingDays;
    private final List<String> warnings;

    public VisaDecision(
            boolean visaRequired,
            VisaType visaType,
            List<DocumentType> requiredDocuments,
            int estimatedProcessingDays,
            List<String> warnings) {

        this.visaRequired = visaRequired;
        this.visaType = visaType;
        this.requiredDocuments = Collections.unmodifiableList(requiredDocuments);
        this.estimatedProcessingDays = estimatedProcessingDays;
        this.warnings = Collections.unmodifiableList(warnings);
    }

    public boolean isVisaRequired() {
        return visaRequired;
    }

    public VisaType getVisaType() {
        return visaType;
    }

    public List<DocumentType> getRequiredDocuments() {
        return requiredDocuments;
    }

    public int getEstimatedProcessingDays() {
        return estimatedProcessingDays;
    }

    public List<String> getWarnings() {
        return warnings;
    }
}
