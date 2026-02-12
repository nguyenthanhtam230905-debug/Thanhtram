public class SumEvenNumbers {

    // Hàm tính tổng số chẵn từ 0 đến n
    public static int sumEven(int n) {

        int sum = 0;

        // Duyệt từ 0 đến n
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }

        return sum;
    }

    // Test chương trình
    public static void main(String[] args) {
        int n = 10;

        System.out.println("Tổng các số chẵn từ 0 đến " + n + " là: " + sumEven(n));
    }
}

