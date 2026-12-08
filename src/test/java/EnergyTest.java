import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class EnergyTest {
    @Test
    public void testLevelOf() {
        assertEquals(EnergyLevel.LOW, EnergyLevel.of(100));
        assertEquals(EnergyLevel.MEDIUM, EnergyLevel.of(121500));
        assertEquals(EnergyLevel.HIGH, EnergyLevel.of(228000));
    }

    @Test
    public void testAdvice() {
        assertEquals("Безопасно", EnergyReport.advice(EnergyLevel.LOW));
        assertEquals("Опасно, нужна защита", EnergyReport.advice(EnergyLevel.HIGH));
    }

    @Test
    public void testMeasureAllSorted() {
        Body[] bodies = {
                new Car("Лада", 1000, 20, 2),
                new Stone("Камень", 2, 10),
                new Ball("Мяч", 0.5, 4, 0.1)
        };
        List<Measurement> list = EnergyReport.measureAll(bodies);
        assertEquals("Мяч", list.get(0).name());
        assertEquals("Лада", list.get(2).name());
        assertEquals(EnergyLevel.HIGH, list.get(2).level());
    }

    @Test
    public void testCountByLevel() {
        Body[] bodies = {
                new Stone("Камень", 2, 10),
                new Ball("Мяч", 0.5, 4, 0.1),
                new Car("Лада", 1000, 20, 2)
        };
        Map<EnergyLevel, Integer> counts = EnergyReport.countByLevel(EnergyReport.measureAll(bodies));
        assertEquals(2, counts.get(EnergyLevel.LOW));
        assertEquals(0, counts.get(EnergyLevel.MEDIUM));
        assertEquals(1, counts.get(EnergyLevel.HIGH));
    }

    @Test
    public void testRecordEquals() {
        Measurement a = new Measurement("Камень", 100, EnergyLevel.LOW);
        Measurement b = new Measurement("Камень", 100, EnergyLevel.LOW);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void testRecordCompare() {
        Measurement small = new Measurement("А", 10, EnergyLevel.LOW);
        Measurement big = new Measurement("Б", 5000, EnergyLevel.MEDIUM);
        assertTrue(small.compareTo(big) < 0);
    }

    @Test
    public void testRecordWrongEnergy() {
        assertThrows(IllegalArgumentException.class,
                () -> new Measurement("А", -1, EnergyLevel.LOW));
    }
}
