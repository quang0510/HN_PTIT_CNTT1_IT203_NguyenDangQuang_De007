import java.util.Scanner;
import java.util.Stack;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // nhập chuỗi ký tự
        System.out.print("Nhập 1 chuỗi ký tự () {} [] : ");
        String str = sc.nextLine();

        if (str == null || str.isEmpty()) {
            System.out.println("Lỗi: chuỗi không hợp lệ");
            return;
        }

        Stack<Character> stack = new Stack<>();
        boolean flag = true;

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            // ngoặc mở
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }

            // ngoặc đóng
            else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    flag = false;
                    break;
                }
                char top = stack.pop();

                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    flag = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            flag = false;
        }

        System.out.printf("Kết quả: %b\n", flag);
    }
}