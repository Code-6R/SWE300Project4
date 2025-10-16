import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Tests {
    @Test
    public void firstRecord() throws FileNotFoundException {
        BirthNameProcessor f = new BirthNameProcessor("baby-names-by-state.csv");
        NameRecord rec = f.getNext();
        assertEquals("AK", rec.state());
        assertEquals(1960, rec.year());
        assertEquals("David", rec.name());
        assertEquals(151, rec.count());
    }
}
