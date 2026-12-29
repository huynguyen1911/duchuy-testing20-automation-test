public class User {
//    Liệt kê các thuộc tính - biến
    int id;
    String fullName;
    String email;
    String password;

//    Hàm
//    Mặc định hàm đang ở chế độ private
//    muốn nơi khác dùng => public
    void xuatThongTin() {
        System.out.println("ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}
