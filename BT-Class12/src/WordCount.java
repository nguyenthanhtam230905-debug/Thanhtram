public class WordCount {

    // Hàm đếm số từ trong chuỗi
    public static int countWords(String str) {

        // Nếu chuỗi null hoặc rỗng
        if (str == null || str.trim().isEmpty()) {
            return 0;
        }

        // Tách chuỗi theo 1 hoặc nhiều khoảng trắng
        String[] words = str.trim().split("\\s+");

        return words.length;
    }

    // Test chương trình
    public static void main(String[] args) {

        String text = " Java is very boring   ";

        System.out.println("Số từ trong chuỗi là: " + countWords(text));
    }
}
