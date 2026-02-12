public class SecondLargest {

    // Hàm tìm giá trị lớn thứ hai
    public static int findSecondLargest(int[] arr) {

        // Nếu mảng có ít hơn 2 phần tử
        if (arr == null || arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        // Duyệt mảng
        for (int num : arr) {

            // Nếu tìm được số lớn hơn max1
            if (num > max1) {
                max2 = max1;   // max1 cũ xuống làm max2
                max1 = num;    // cập nhật max1 mới
            }

            // Nếu num nằm giữa max1 và max2
            else if (num > max2 && num < max1) {
                max2 = num;
            }
        }

        return max2;
    }

    // Test chương trình
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20};

        int result = findSecondLargest(arr);

        if (result == Integer.MIN_VALUE) {
            System.out.println("Mảng không đủ phần tử để tìm số lớn thứ hai.");
        } else {
            System.out.println("Giá trị lớn thứ hai là: " + result);
        }
    }
}
