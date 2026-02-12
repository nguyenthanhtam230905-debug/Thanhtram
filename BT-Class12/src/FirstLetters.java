public class FirstLetters {

    // Hàm lấy chữ cái đầu của mỗi từ
    public static String getFirstLetters(String str) {

        // Nếu chuỗi null hoặc rỗng
        if (str == null || str.trim().isEmpty()) {
            return "";
        }

        // Tách chuỗi thành các từ
        String[] words = str.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        // Lấy ký tự đầu mỗi từ
        for (String word : words) {
            result.append(word.charAt(0));
        }

        return result.toString();
    }

    // Test chương trình
    public static void main(String[] args) {

        String text = "   Java   is   very fun   ";

        System.out.println("Chữ cái đầu của mỗi từ: " + getFirstLetters(text));
    }
}

