import java.util.*;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử của danh sách : ");
        int n = sc.nextInt();
        if (n <= 0 ){
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

        List <Integer> list = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            System.out.printf("Phần thử %d : ", i+1);
            int a = sc.nextInt();
            if (a < 0 ) {
                System.out.println("Số nhập vào phải > 0");
                return ;
            }
            list.add(a);
        }

        // tìm số lớn nhất trong danh sách
            int max = 0;
        for (int ele : list){
            if (ele > max){
                max = ele ;
            }
        }

        System.out.printf("số lớn nhất trong danh sách là : %d",max);

        // hiển thị danh sách theo thứ tự tăng dần
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n -1 -i; j++) {

                int k = list.get(j);
                int m = list.get(j+1);

                if(k > m){
                    int temp = k;
                    list.set(j  , m );
                    list.set(j+1 , temp);

                }
            }
        }

        System.out.println(" \ndanh sách sắp xếp tăng dần : "+list);

        // tính giá trị trung bình (double)
        double avg = 0;
        int sum = 0 ;
        for (int ele : list){
            sum += ele ;

            avg =(double) sum / list.size();
        }

        System.out.printf("\ngiá trị trung bình : %.2f" , avg);

        // đếm số lượng số chẵn , số lẻ

        int chan = 0;
        int le = 0;

        for (int ele : list){
            if (ele % 2 == 0){
                chan++;
            }else {
                le++;
            }
        }
        System.out.printf("\nsố lượng số chẵn : %d", chan);
        System.out.printf("\nsố lượng số lẻ : %d ", le);
    }
}
