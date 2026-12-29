//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Tạo đối tượng User -> Object
        User user1 = new User();
        user1.email = "abc@gmail.com";
        user1.id = 1;
        user1.fullName = "Nguyen Van A";
        user1.password = "password123";
        System.out.println(user1.email);
        System.out.println(user1.fullName);
        System.out.println(user1.id);
        System.out.println(user1.password);
        System.out.println("Xuất thông tin");
        user1.xuatThongTin();

//        Giả lập class chuyển để test
        LoginPage loginPage = new LoginPage();
        loginPage.goToPage();
        loginPage.login("admin", "123456");
        System.out.println(loginPage.checkLoginSuccess());

//        Register
        RegisterPage registerPage = new RegisterPage();
        registerPage.goToPage();
        registerPage.register("user", "123456", "123456", "Le Thi B", "email@gmail.com");
        System.out.println(registerPage.checkRegisterSuccess());
    }
}