package visa.rules;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.nio.file.*;
import java.util.List;

public class RuleLoader {

    public static List<VisaRule> loadRules(String path) throws Exception {
        String json = new String(Files.readAllBytes(Paths.get(path)));
        return new Gson().fromJson(
                json,
                new TypeToken<List<VisaRule>>() {}.getType()
        );
    }
}
