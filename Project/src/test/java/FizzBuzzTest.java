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
    // ===== เงื่อนไขข้อ 2 (Buzz) =====
    @Test
    void multipleOf5_returnsBuzz() {
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
        assertEquals("Buzz", fb.convert(100));
    }

    @Test
    void notMultipleOf5_returnsNumber() {
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
        assertEquals("98", fb.convert(98));
    }
     // ===== เงื่อนไขข้อ 3 (FizzBuzz) =====
    @Test
    void multipleOf3And5_returnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.convert(15));
        assertEquals("FizzBuzz", fb.convert(30));
        assertEquals("FizzBuzz", fb.convert(90));
    }
}
