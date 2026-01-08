package visa.rules;

import java.util.List;
import visa.enums.*;

public class VisaRule {

    public Country destination;
    public PassportCountry passport;
    public TravelPurpose purpose;
    public int maxStayDays;

    public boolean visaRequired;
    public VisaType visaType;
    public List<DocumentType> documents;
    public int processingDays;
}
