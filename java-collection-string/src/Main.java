import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> arr = List.of(4, 1, 5, 8, 3);

//        Đếm số phần tử
        System.out.println(arr.size());
//        Muốn lấy phần tử
        System.out.println(arr.get(0));     // Lấy phần tử thứ 1
//        Kiểm tra xem phần tử có trong arr không
        System.out.println(arr.contains(5));
//        Lấy 1 nhóm các phần tử trong arr
        System.out.println(arr.subList(1, 3));

//        Thêm, xóa, sửa, hiển thị
//        => ArrayList vì List.of không thể sửa giá trị của arr được
        List<Integer> list = new ArrayList<>();
        list.add(5);    // Thêm phần tử vào cuối array (list)
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(4);
        list.add(3);
        System.out.println(list);

//        Xóa
        list.remove(0);     // Xóa phần tử đầu tiên của mảng
        System.out.println(list);

//        Vì số 2 không phải là Object nên phải convert về Object Integer
        list.remove(Integer.valueOf(6));
        System.out.println(list);

//        Xóa theo điều kiện cho trước
//        x -> x % 2 == 0 => lambda function
        list.removeIf(x -> x % 2 == 0);
        System.out.println(list);

//        Sửa
//        Tham số 1: Index của phần tử muốn sửa
//        Tham số 2: Giá trị (value) mới
        list.set(0, 4);
        System.out.println(list);

//        Sort, tìm kiếm
        Collections.sort(list); // Default: sắp xếp tăng dần
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder()); // sort giảm dần
        System.out.println(list);
//        * LƯU Ý: dùng Collections.sort sẽ làm thay đổi thứ tự phần tử của mảng
//        MUỐN GIỮ LẠI arr gốc => stream
        List<Integer> copyList = list.stream().sorted().toList();
        System.out.println("List gốc " + list);
        System.out.println("List sau khi sort: " + copyList);

//        Xử lý chuỗi
//        String => KHÔNG THỂ SỬA DỮ LIỆU ĐƯỢC
//        StringBuilder => SỬA DỮ LIỆU ĐƯỢC
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.length());    // đếm ký tự
        System.out.println(sb.charAt(0));   // lấy ký tự thứ i trong chuỗi

//        Cắt chuỗi
//        1. Lấy chuỗi từ vị trí thứ 0 -> 4
//        Tham số 1: index bắt đầu lấy ký tự
//        Tham số 2: Lấy bao nhiêu ký tự
        System.out.println(sb.substring(0, 5)); // Hello
//        LƯU Ý: nếu không truyền tham số 2 => Lấy từ index thứ i đến hết
        System.out.println(sb.substring(6));    // World

//        In hoa, in thường => convert string
        String str = sb.toString();
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());

//        So sánh chuỗi => dùng equals (phân biệt hoa thường)
//        hoặc equalsIgnoreCase (không phân biệt hoa thường)
        System.out.println(str.equals("hello world"));
        System.out.println(str.equalsIgnoreCase("hello world"));

//        Trong Automation Test dùng khá nhiều
//        Dùng trong trường hợp test nhiều data


//        BTVN
//        https://apicrm.cybersoft.edu.vn/files/13-05-2025-04-06-26-09-11-2024-08-19-13-bai-tap-java-for-tester-(1).pdf?fbclid=IwY2xjawWQuptleHRuA2FlbQIxMABwZG9mBWJyaWQRMTV5T3RaVHJ3MHZBd0VPNmVzcnRjBmFwcF9pZBAyMjIwMzkxNzg4MjAwODkyAAEfXfl3QPBKXUoLKMCUal_zwDX1BNrnNK11k_651uKovgoNs9chwmpq7rMjVZU_aem_6IphRXzcJTgYN2vGXpw7Pw


//        Cấp độ *
//        Bài 1: Xóa nguyên âm của 1 chuỗi
//        Input: String
//        Output: String
//        Process: dùng vòng lặp để duyệt từng ký tự trong chuỗi
//        Nếu ký tự đang xet nằm trong bộ nguyên âm (u, e, o , a, i)
//        => Xóa
//        Ngược lại => Bỏ qua
//        Dùng StringBuilder để xóa, sửa chuỗi
        System.out.println("Bài 1: Xóa nguyên âm");
        String str1 = "Hello World";
        System.out.println(xoaNguyenAm(str1));

//        Bài 4: Đếm số từ trong 1 chuỗi
//        VD: Xin chào các bạn => 4
//        Input: String
//        Output: int
//        Process: split() để tách từ 1 chuỗi => 1 mảng các chuỗi
//        Xin chào các bạn => ["Xin", "chào", "các", "bạn"]
//        Trường hợp unhappy case:
//        Xóa space ở 2 đầu của chuỗi => Dùng hàm trim()
//        xóa spaces thừa giữa các từ => Dùng \\s+
        System.out.println("Bài 4: Đếm số từ trong 1 chuỗi");
        String str4 = "     Xin   chào các bạn      ";
        String str4_1 = "             ";
        System.out.println(demSoTuTrongChuoi(str4_1));

//        Bài 5: In hoa chữ cái đầu tiên của mỗi từ
        System.out.println("Bài 5: In hoa chữ cái đầu tiên của mỗi từ");
        String str5 = "Xin   chào các bạn      ";
        System.out.println(inHoaChuCaiDauTienCuaMoiTuTrongChuoi(str5));



//        Cấp độ **
//        Bài 2: Kiểm tra chuỗi đối xứng
//        Input: String
//        Output: Boolean
//        Process:
//        int left = 0; int right = s.length - 1
//        Dùng while vì không biết rõ có bao nhiêu ký tự
//        Điều kiện dừng: trái vào phải chưa đụng nhau => left < right
        System.out.println("Bài 2: Kiểm tra chuỗi đối xứng");
        String chuoiDoiXung = "mAdaM";
        String chuoiKhongDoiXung = "Hello";
        System.out.println(kiemTraChuoiDoiXung(chuoiDoiXung));
    }

    public static String xoaNguyenAm(String str) {
        StringBuilder sb = new StringBuilder();
        String NGUYEN_AM = "aeiuoAEIUO";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(NGUYEN_AM.indexOf(c) == -1) {    // Không phải nguyên âm
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static int demSoTuTrongChuoi(String str) {
        if(str.isBlank()) return 0;
//        Dùng split() để tách chuỗi
        String[] arr = str.trim().split("\\s+");
        return arr.length;
    }

    public static String inHoaChuCaiDauTienCuaMoiTuTrongChuoi(String str) {
        if(str.isBlank()) return "";
        StringBuilder sb = new StringBuilder();
        String[] strArr = str.trim().split("\\s+");
//        Để duyệt từng từ trong mảng => for cải tiến
        for(String s : strArr) {
//            Lấy ký tự đầu tiên của mỗi từ
//            char => Character
            Character c = Character.toUpperCase(s.charAt(0));
            sb.append(c).append(" ");
        }
        return sb.toString();
    }

    public static boolean kiemTraChuoiDoiXung(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right)))
                return false;
            left++;
            right--;
        }
        return true;
    }
}