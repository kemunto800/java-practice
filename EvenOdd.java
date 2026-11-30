public class EvenOdd {
    public static void main(String[] args) {
        int result = 0;

        for (int n = 5; n >= 4; n--) {
            if (n % 2 == 0) {
                result = 10;
            } else {
                result = 20;
            }
            System.out.println(result);
        }
    }
}