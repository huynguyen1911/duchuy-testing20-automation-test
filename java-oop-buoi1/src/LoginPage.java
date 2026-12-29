public class LoginPage {
//    Thuộc tính: thẻ trên login page: inputUsername
//    inputPassword, loginBtn,...
    String inputUsername;
    String inputPassword;
    String loginBtn;

    public void goToPage() {
        System.out.println("Go to login page");
    }

//    Phải tạo tham số username, password để đối tượng loginTest truyền thông tin vào
    public void login(String username, String password) {
        System.out.println("Fill username: " + username);
        inputUsername = username;
        System.out.println("Fill password: " + password);
        inputPassword = password;
        System.out.println("Click loginBtn");
    }

//    Hàm để kiếm tra kết qủa thực tế (actual) và kết quả mong đợi (expected)
//    Kết quả trả về => boolean
    public boolean checkLoginSuccess() {
        System.out.println("Check login success");
        return true;
    }
}
