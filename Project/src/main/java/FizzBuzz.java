public class FizzBuzz {

    // ===== เงื่อนไขข้อ 1 (Fizz): ผลคูณของ 3 =====
    public boolean isFizz(int number) {
        return number % 3 == 0;
    }

    // ===== เงื่อนไขข้อ 2 (Buzz): ผลคูณของ 5 =====
    public boolean isBuzz(int number) {
        return number % 5 == 0;
    }

    public String convert(int number) {
        if (isFizzBuzz(number))
            return "FizzBuzz";
        if (isFizz(number))
            return "Fizz";
        if (isBuzz(number))
            return "Buzz";
        return String.valueOf(number);
    }

        // ===== เงื่อนไขข้อ 3 (FizzBuzz): ผลคูณของทั้ง 3 และ 5 =====
    public boolean isFizzBuzz(int number) {
        return isFizz(number) && isBuzz(number);
    }

    public static void main(String[] args) {
        FizzBuzz fb = new FizzBuzz();
        for (int i = 1; i <= 100; i++) {
            System.out.println(fb.convert(i));
        }
    }
}
