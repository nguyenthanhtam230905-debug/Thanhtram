import java.util.HashSet;

public class RemoveDuplicateCharacters {

    // Hàm xóa ký tự lặp lại
    public static String removeDuplicates(String str) {

        // Nếu chuỗi null hoặc rỗng
        if (str == null || str.isEmpty()) {
            return "";
        }

        HashSet<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();

        // Duyệt từng ký tự trong chuỗi
        for (char c : str.toCharArray()) {

            // Nếu ký tự chưa xuất hiện thì thêm vào kết quả
            if (!seen.contains(c)) {
                seen.add(c);
                result.append(c);
            }
        }

        return result.toString();
    }

    // Test chương trình
    public static void main(String[] args) {

        String text = "banana";

        System.out.println("Chuỗi sau khi xóa ký tự lặp: " + removeDuplicates(text));
    }
}
