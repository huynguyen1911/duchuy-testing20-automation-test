import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Vòng lặp
//        for (khuyên dùng cho automation test), while, do...while
//        B1: Điều kiện để bắt đầu vòng lặp
//        B2: Tìm điều kiện kết thúc vòng lặp (QUAN TRỌNG)
//        B3: Bước nhảy để tiến tới điều kiện đúng (QUAN TRỌNG)
//        for(<điều kiện bắt đầu vòng lặp>; <điều kiện dừng>; <bước nhảy>) {
//          // code ở đây
//        }

//        Bài 1: In các số từ 1 -> 50
//        Có biến chạy (i) để chạy xuyên suốt vòng lặp
//        B1: Điều kiện bắt đầu vòng lặp: 1 = 1
//        B2: Điều kiện dừng: i <= 50
//        B3: Bước nhảy: i = i + 1 -> i++
//        for (int i = 1; i <= 50; i++) {}
//        => TẠO FUNCTION CHO BÀI 1
        inSo1Den50();

//        Bài 2: Tính tổng các số từ 1 đến 50
//        B1: Điều kiện bắt đầu vòng lặp: i = 1
//        B2: i <= 50
//        B3: i++
//        Biến sum để cộng dồn các số từ 1 -> 50
        tong1Den50();

//        Bài 3: Tính tổng các số chẵn từ 1 -> 100
        tongChan1Den100();

//        Bài 4: In bảng cửu chương bất kỳ (n: 2 -> 9)
        inBangCuuChuong(4);

//        MẢNG - ARRAY
        int[] arr = {4, 1, 5, 8, 9, 10};
//        Bài 1: in các số trong arr
        System.out.println("Các phần tử trong mảng: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

//        Bài 2: In các số chẵn trong arr
        System.out.println("Các phần tử chẵn trong mảng: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0)
                System.out.println(arr[i]);
        }

//        Bài 3: Tìm số lớn nhất trong arr
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (max <= arr[i])
                max = arr[i];
        }
        System.out.println("Phần tử lớn nhất trong mảng là: " + max);

//        Bài 4: Đảo ngược mảng
//        4, 1, 5, 8, 9, 10
//        In ra: 10, 9, 8, 5, 1, 4
        System.out.println("In ra mảng đảo ngược: ");
        for (int i = arr.length-1; i >= 0; i--) {
            System.out.println(arr[i]);
        }

//        Bài 5: Sắp xếp arr theo thứ tự tăng dần
//        Dùng thư viện java để hỗ trợ sắp xếp
//        => Arrays có sẵn của java
//        => sort()
//        LƯU Ý: hàm sort này sẽ thay đổi vị trí các phần tử của mảng
//        KHUYÊN: Sao chép ra mảng mới rồi sử dụng hàm sort() lên mảng mới đó => copyOf
        int[] copyArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copyArr);
//        In các phânf tử của mảng copyArr => toString()
        System.out.println("Mảng sau khi đã sắp xếp: " + Arrays.toString(copyArr));

//        Load dữ liệu lên từ file csv, excel, và lưu vào java
//        Hiểu cách lưu trữ đối tượng và java => object, json
//        Đối tượng users: taiKhoan, matKhau, expected
//        {"admin", "123456", "success"},
//        {"user", "123456", "fail"}
//        => LƯU THEO DẠNG MA TRẬN (MATRIX) => M (số hàng) x N (số cột)
//        String[][]
        String[][] duLieu = {
                {"admin", "123456", "successs"},
                {"user", "123456", "fail"}
        };
//        Dùng 2 vòng for lồng nhau
//        Vòng for 1 ứng với số hàng
//        Vòng for 2 ứng với số cột
        for (int hang = 0; hang < duLieu.length; hang++) {
            for (int cot = 0; cot < duLieu[hang].length; cot++) {
                System.out.println(duLieu[hang][cot]);
            }
        }

//        Ánh xạ automation test - Selenium
//        TestNG
//        Load dữ liệu => Object[][]
    }

    public static void inSo1Den50() {
        System.out.println("In cac so tu 1 den 50:");
        for(int i =1; i <= 50; i++) {
            System.out.println(i);
        }
    }

    public static void tong1Den50() {
        int sum = 0;
        for(int i = 1; i <= 50; i++) {
            sum += i;
        }
        System.out.println("Tổng từ 1 đến 50: " + sum);
    }

    public static void tongChan1Den100() {
        int sum = 0;
        for(int i = 2; i <= 100; i++) {
            if (i % 2 == 0)
                sum += i;
        }
        System.out.println("Tổng các số chẵn từ 1 -> 100: " + sum);

//        Cách 2:
//        for(int i = 2; i <= 100; i += 2) {
//                sum += i;
//        }
    }

    public static void inBangCuuChuong(int n) {
        if (n < 2 || n > 9) {
            System.out.println("Nhập vào số từ 2 đến 9!");
            return; // Dừng ngay tại đây vị n nằm ngoài 2-9
        }
        System.out.println("Bảng cửu chương " + n + ":");
        for(int i = 1; i <= 10; i++) {
//            Cách 1: Nối chuỗi => hơi phức tạp
            System.out.println(n + " x " + i + " = " + (n*i));

//            Cách 2: dùng String.format
//            %d => số nguyên
//            %s => string
//            %f => số thực
//            %b => boolean
//            %n => xuống dòng
//            %c => char
//            flag thường gặp
//            - => căn trái => String.format("%-5d|", 42) => "42     |"  (5 spaces)
//            0 => đếm số 0 => String.format("%05d", 42) => "0042" (thêm số 0 cho đủ 5 spaces?)
            String format = String.format("%d x %d = %d", n, i, (n*i));
            System.out.println(format);
        }
    }
}