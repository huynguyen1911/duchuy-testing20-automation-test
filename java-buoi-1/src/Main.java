import java.util.Scanner; // khai

// Tên class trong file phải trùng với tên file
public class Main {
//    tên main không được sửa vì đây là nơi java chạy code
    public static void main(String[] args) {
//      Đây là comment code
//      Java sẽ không đi qua những comment code này
//      Làm quen in dữ liệu ra màn hình terminal
        System.out.println("Hello World");

        System.out.println("Tôi tên là Huy");
        System.out.println("Tôi học khóa automation testing");

//      1. Học khai báo biến
//      số (số nguyên, số thực, chuỗi, ký tự)
//      <Kiểu dữ liệu> <Tên biến>;
//      <Kiểu dữ liệu> <Tên biến> = <Giá trị mặc định>;
        int soTestCase = 10;
        String ten = "Nguyễn Văn A";
        double thoiGian = 10.5;
        boolean isTrue = true;

        System.out.println(soTestCase);
        System.out.println(ten);
        System.out.println(thoiGian);
        System.out.println(isTrue);

//      Ép kiểu
//      Số thực -> số nguyên
        int a = (int) 10.5;
//      Chuỗi -> số
        int timeout = Integer.parseInt("10");
//      Số => Chuỗi
        String num = String.valueOf(10);

//      Hằng số - biến lưu trữ giá trị không đổi
//      BASE_URL, TIMEOUT, USERNAME, TOKEN,...
        final String BASE_URL = "https://www.google.com/";

//      In chuột - 150000 - true
        String tenSanPham = "chuot";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + " - " + giaTien + " - " + isThanhToan);

//      Nhập dữ liệu từ bàn phím
//      => Scanner
//      B1: Tạo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);

//      Nhập dữ liệu từ bàn phím => label, thông báo cho user là nhập cái gì
//        System.out.print("Moi ban nhap so: ");
//        int number1 = Integer.parseInt(scanner.nextLine());
//        System.out.println(number1);
//
//        System.out.print("Moi ban nhap ho ten: ");
//        String name = scanner.nextLine();
//        System.out.println(name);

//      LƯU Ý: NẾU VỪA NHẬP SỐ VỪA NHẬP CHỮ
//      DÙNG nextLine() ĐỂ NHẬP CHỮ
//      NƠI NÀO DÙNG KIỂU DỮ LIỆU KHÁC => CONVERT VỀ KIỂU TƯƠNG ỨNG
//      VD: Integer.parseInt(scanner.nextLine())
//          Double.parseDouble(scanner.nextLine())
//          Boolean.parseBoolean(scanner.nextLine())

//        System.out.print("Moi ban nhap so thuc: ");
//        double number2 = Double.parseDouble(scanner.nextLine());
//        System.out.println(number2);


//      Toán tử: +, -, *, /(chia lấy phần nguyên), %(chia lấy phần dư)
        int number3 = 10;
        int number4 = 11;
        int sum = number3 + number4;
        System.out.println("Tong 2 so number va number4 la: " + sum);
//      Cách 2: Không tạo biến sum, gán trực tiếp trong println
        System.out.println("Tong 2 so number va number4 la: " + (number3 + number4));

        number3 += 1; // number3 = number3 + 1
        number3 += 10; // number3 = number3 + 10
        number3++; // number3 = number3 + 1
        ++number3; // number3 = number3 + 1

        int num5 = 10;
        int num6 = num5++; // Gán giá trị num5(10) cho num6(10), sau đó tăng giá trị num5 lên 1 đơn vị (11)
        System.out.println(num5); // 11
        System.out.println(num6); // 10

        int num7 = ++num5; // Tăng num5 lên 1 đơn vị sau đó mới gán cho num7

//      Phép trừ tương tự
//      LƯU Ý: Phép nhân và phép chia KHÔNG có **, //, và %%
//      Nhưng cho phép *=, /=, %=
//      VD: num7 *= 3;
//      num7 /= 2;
//      num7 %= 4;

//      Phép toán logic
        int expected = 200;
        int actual = 404;
        boolean result1 = expected == actual; // false
        boolean result2 = expected != actual; // true
//      LƯU Ý: CÁC PHÉP TOÁN SO SÁNH NÀY LUÔN ĐI KÈM VỚI CONDITION STATEMENT
//      VÀ TOÁN TỬ BA NGÔI (BẢN RÚT GỌN CỦA IF-ELSE)
//      Nối nhiều điều kiện (&&, ||)
//      &&: Chỉ TRUE khi các điều kiện đều là TRUE
//      ||: Chỉ FALSE khi các điều kiênj đều là FALSE
//      ! (phủ định) => làm gọn code
//      ìf (expected == false) = if (!expected)


//      IF-ELSE STATEMENT
//      Bài 1: Kiểm tra tính chẵn lẻ của số nguyên
        int soNguyen = 11;
        kiemTraChanLe(soNguyen);
//      Số chẵn là số chia hết cho 2 => (soNguyen % 2 == 0)
//      Số lẻ => (soNguyen % 2 != 0) || (soNguyen % 2 == 1)
//        if (soNguyen % 2 == 0) {
//            System.out.println("so " + soNguyen + " la so chan");
//        } else {
//            System.out.println("so " + soNguyen + " la so le");
//        }



//      Bài 2: Xếp loại học lực của học sinh dựa vào điểm trung bình
//      9 <= diemTB <= 10  => Xuất xắc
//      8 <= diemTB < 9  => Giỏi
//      6.5 <= diemTB < 8 => Khá
//      5 <= diemTB < 6.5   => Trung bình
//      diemTB < 5 => YẾU
//      Cách 1: IF - ELSE IF - ... - ELSE
        double diemTB = 9.8;
//      TH1: 9 -> 10
//      LƯU Ý: JAVA KHÔNG HỖ TRỢ 9 <= diemTB <= 10
//      => Tách thành 2 điều kiện
//      Do cần thỏa 2 điều kiện => dùng && để nối 2 điều kiện

//      TESTER - cần phải kiểm tra 0 <= diemTB <= 10
//      Nếu ngoài range => báo lỗi
        xepLoaiHocLuc(diemTB);



//      Bài 3: Tìm số lớn nhất trong 3 số nguyên
        int so1 = 5;
        int so2 = 2;
        int so3 = 10;
//      maximum = 10
//      gán 1 số bất kỳ làm số "lớn nhất"
//      Nếu số đang xét > số "lớn nhất" => gán số đang xét là số "lớn nhất"
//      ngược lại => bỏ qua và xét tiếp các số còn lại
//      Cách này sẽ dùng cho việc duyệt mảng số.....
        int maximum = soLonNhat(so1, so2, so3);
        System.out.println("So lon nhat la " + maximum);


//      VIẾT HÀM
//      HIỆN TẠI: Trong hàm main có quá nhiều dòng code. muốn chạy dòng code nào thì phải comment code ở chỗ khác đi
//      => Quá cồng kềnh, phức tạp, khó đọc
//      GIẢI QUYẾT: Tách nhỏ các dòng code thành các dòng riêng lẻ
//                  Muốn dùng thì gọi hàm

//      CÚ PHÁP
//      <Phạm vi truy cập: public(hay dùng), private, protected> <Kiểu dữ liệu hàm> <Tên hàm> (<Chứa các tham số>) {
//          Logic Code
//      }

//      CÁCH 2: SWITCH CASE
        String browser = "chrome";
        switch(browser) {
            case "chrome":
                System.out.println("Moi ban dung trinh duyet chrome");
                break;
            case "firefox":
                System.out.println("Moi ban dung trinh duyet firefox");
                break;
            default:
                System.out.println("Moi ban dung trinh duyet khac");
        }
    }




//    Bài 1: Viết hàm kiểm tra tính chẵn lẻ của một số nguyên
//    Nguyên tắc mô hình 3 khối
//    input - output - process
//    input: số nguyên -> int soNguyen -> tham số của hàm
//    output: tùy yêu cầu
//      - in true/false => boolean -> Kiểu dữ liệu của hàm
//      - in thông báo => void
//    process:
//      soNguyen % 2 == 0 => số chẵn
//      ngược lại => số lẻ
    public static void kiemTraChanLe(int soNguyen) {
        if (soNguyen % 2 == 0)
            System.out.println("So " + soNguyen + " la so chan");
        else
            System.out.println("So " + soNguyen + " la so le");
    }


//    Bài 2: Tìm số lớn nhất trong 3 số
//    input: 3 số nguyên: int so1, int so2, int so3
//    output: số lớn nhất => Kiểu dữ liệu: int
//    process:
    public static int soLonNhat(int so1, int so2, int so3) {
        int maximum = so1;
        if (so2 > maximum)
            maximum = so2;
        if (so3 > maximum)
            maximum = so3;
        return maximum;
    }


//    Bài 3: Xếp loại học lực học sinh dựa vào diemTB
//    input: double diemTB
//    output: in ra học lực => void
//    process:
    public static void xepLoaiHocLuc(double diemTB) {
        if(9 <= diemTB && diemTB <= 10) {
            System.out.println("Xuất xắc");
        } else if (8 <= diemTB && diemTB < 9) {
            System.out.println("Giỏi");
        } else if (6.5 <= diemTB && diemTB < 8) {
            System.out.println("Khá");
        } else if (5 <= diemTB && diemTB < 6.5) {
            System.out.println("Trung bình");
        } else {
            System.out.println("Yếu");
        }
    }
}