public class RegisterPage {
    String inputUsername;       // Sau này sẽ sử dụng By trong selenium - dịad chỉ trên page
    String inputPassword;
    String reInputPassword;
    String inputFullname;
    String inputEmail;
    String registerBtn;

    void goToPage() {
        System.out.println("Go to register page");
    }

    void register(String username, String password, String passwordAgain, String fullName, String email) {
        System.out.println("Input username: " + username);
        inputUsername = username;
        System.out.println("Input password: " + password);
        inputPassword = password;
        System.out.println("Re-input password: " + passwordAgain);
        reInputPassword = passwordAgain;
        System.out.println("Input full name: " + fullName);
        inputFullname = fullName;
        System.out.println("Input email: " + email);
        inputEmail = email;
        System.out.println("Click registerBtn");
    }

    public boolean checkRegisterSuccess() {
        System.out.println("Check register success");
        return true;
    }
}
