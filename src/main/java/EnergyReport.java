import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

// Рабочие сценарии: измерить тела, отсортировать, посчитать по уровням, дать совет.
public class EnergyReport {

    // из тела делаем запись с результатом измерения
    public static Measurement measure(Body body) {
        return new Measurement(body.getName(), body.energy(), body.getLevel());
    }

    // измеряем все тела и сортируем по энергии (Measurement умеет сравниваться)
    public static List<Measurement> measureAll(Body[] bodies) {
        List<Measurement> result = new ArrayList<>();
        for (Body b : bodies) {
            result.add(measure(b));
        }
        Collections.sort(result);
        return result;
    }

    // сколько тел на каждом уровне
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

    // совет в зависимости от уровня - switch по enum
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
