public class FizzBuzz {

    // ===== เงื่อนไขข้อ 1 (Fizz): ผลคูณของ 3 =====
    public boolean isFizz(int number) {
        return number % 3 == 0;
    }

    public String convert(int number) {
        if (isFizz(number)) return "Fizz";
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        FizzBuzz fb = new FizzBuzz();
        for (int i = 1; i <= 100; i++) {
            System.out.println(fb.convert(i));
        }
    }
}
