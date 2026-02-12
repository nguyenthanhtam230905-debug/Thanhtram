public class RemoveVowels {

    public static String removeVowels(String s) {
        String vowels = "aeiouAEIOU"; // nguyên âm cả thường + hoa
        StringBuilder result = new StringBuilder();

        // duyệt từng ký tự trong chuỗi
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            boolean isVowel = false;

            // kiểm tra xem ký tự có phải nguyên âm không
            for (int j = 0; j < vowels.length(); j++) {
                if (ch == vowels.charAt(j)) {
                    isVowel = true;
                    break;
                }
            }

            // nếu không phải nguyên âm thì giữ lại
            if (!isVowel) {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeVowels("Cybersoft")); // Cbrsft
        System.out.println(removeVowels("hello"));     // hll
    }
}
