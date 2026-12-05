import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    private final FizzBuzz fb = new FizzBuzz();

    // ===== เงื่อนไขข้อ 1 (Fizz) =====
    @Test
    void multipleOf3_returnsFizz() {
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(6));
        assertEquals("Fizz", fb.convert(99));
    }

    @Test
    void notMultipleOf3_returnsNumber() {
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
        assertEquals("98", fb.convert(98));
    }
}
