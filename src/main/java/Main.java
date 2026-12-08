import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Body[] bodies = {
                new Car("Лада", 1000, 20, 2),
                new Stone("Камень", 2, 10),
                new Ball("Мяч", 0.5, 4, 0.1),
                new Car("Мотоцикл", 200, 30, 1)
        };

        List<Measurement> list = EnergyReport.measureAll(bodies);
        EnergyReport.print(list);

        System.out.println();
        Map<EnergyLevel, Integer> counts = EnergyReport.countByLevel(list);
        for (EnergyLevel level : EnergyLevel.values()) {
            System.out.println("Уровень " + level.getTitle() + ": " + counts.get(level));
        }

        System.out.println();
        Measurement first = list.get(0);
        Measurement same = new Measurement(first.name(), first.energy(), first.level());
        System.out.println(first);
        System.out.println("equals: " + first.equals(same));

        Measurement faster = new Measurement(first.name(), 5000, EnergyLevel.of(5000));
        System.out.println("Новое измерение: " + faster);
    }
}
