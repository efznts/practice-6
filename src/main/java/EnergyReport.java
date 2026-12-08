import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EnergyReport {

    public static Measurement measure(Body body) {
        return new Measurement(body.getName(), body.energy(), body.getLevel());
    }

    public static List<Measurement> measureAll(Body[] bodies) {
        List<Measurement> result = new ArrayList<>();
        for (Body b : bodies) {
            result.add(measure(b));
        }
        Collections.sort(result);
        return result;
    }

    public static Map<EnergyLevel, Integer> countByLevel(List<Measurement> list) {
        Map<EnergyLevel, Integer> counts = new EnumMap<>(EnergyLevel.class);
        for (EnergyLevel level : EnergyLevel.values()) {
            counts.put(level, 0);
        }
        for (Measurement m : list) {
            counts.put(m.level(), counts.get(m.level()) + 1);
        }
        return counts;
    }

    public static String advice(EnergyLevel level) {
        return switch (level) {
            case LOW -> "Безопасно";
            case MEDIUM -> "Нужна осторожность";
            case HIGH -> "Опасно, нужна защита";
        };
    }

    public static void print(List<Measurement> list) {
        for (Measurement m : list) {
            System.out.println(m.name() + ": E = " + m.energy() + " Дж, уровень "
                    + m.level().getTitle() + " - " + advice(m.level()));
        }
    }
}
