import java.util.*;

public class Bai2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // nhập chuỗi :
        System.out.print("Nhập 1 chuỗi: ");
        String str = sc.nextLine();

        if (str == null ) {
            System.out.print("Lỗi : chuỗi không hợp lệ");
            return;
        }

        str = str.toLowerCase();

        // key: ký tự , value: số lần xuất hiện
        Map<Character, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            if (c == ' ') {
                continue; // bỏ khoảng trắng
            }

            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        System.out.println("Số lần xuất hiện:");
        System.out.println(map);

        // tìm ký tự xuất hiện nhiều nhất
        char maxChar = ' ';
        int max = 0;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        System.out.printf("Ký tự xuất hiện nhiều nhất: %c (%d lần)\n", maxChar, max);

        // đưa key vào list để sắp xếp
        List<Character> keys = new ArrayList<>(map.keySet());

        for (int i = 0; i < keys.size() - 1; i++) {
            for (int j = 0; j < keys.size() - 1 - i; j++) {

                if (keys.get(j) > keys.get(j + 1)) {

                    char temp = keys.get(j);
                    keys.set(j, keys.get(j + 1));
                    keys.set(j + 1, temp);
                }
            }
        }

        System.out.println("Sắp xếp A-Z:");

        for (char ele : keys) {
            System.out.printf("%c : %d\n", ele, map.get(ele));
        }
    }
}