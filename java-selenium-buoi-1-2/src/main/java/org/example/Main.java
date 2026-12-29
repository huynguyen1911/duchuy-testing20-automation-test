package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void login() throws InterruptedException {
        //        B1: Mở trình duyệt chrome
        WebDriver driver = new ChromeDriver();
//        B2: Phóng to cửa sổ trình duyệt
        driver.manage().window().maximize();
//        B3: Mở trang web
        driver.get("https://demo5.cybersoft.edu.vn/");

//        B4: Tìm icon avatar
//        <img class="h-10" src="https://cdn-icons-png.flaticon.com/512/6596/6596121.png">
//        tagName -> img -> hạn chế dùng vì có nhiều thẻ cùng tên -> Khó tìm đúng thẻ cần lấy
//        id -> không có -> bỏ qua
//        name -> không có -> bỏ qua
//        className -> h-10
//        linkText -> không có -> bỏ qua
//        css -> có
//        xpath -> //img[@src="https://cdn-icons-png.flaticon.com/512/6596/6596121.png"]
//        => Tìm tất cả các thẻ tên là img mà có src = https://cdn-icons-png.flaticon.com/512/6596/6596121.png
//        //img -> tìm tất cả thẻ có tên là img trong HTML
//        Cần có địa chỉ để lưu trữ địa chỉ thẻ HTML (img)
        Thread.sleep(3000);
//        Tìm theo xpath
//        By avatar = By.xpath("//img[@src=\"https://cdn-icons-png.flaticon.com/512/6596/6596121.png\"]");
//        Tìm theo class name
        By avatar = By.className("h-10");

//        Cần có đối tượng để tìm thẻ trên HTML dựa vào địa chỉ
//        WebElement để đại diện cho thẻ HTML
        WebElement avatarElement = driver.findElement(avatar);
        avatarElement.click();


//        B5: Tìm nút đăng nhập và click vào đó
//        <button class="block text-center px-5 w-full rounded py-2 text-sm text-gray-700 hover:bg-gray-300 ">Đăng nhập</button>
//        LƯU Ý: KHÔNG NÊN COPY TOÀN BỘ CÁC CLASS CSS VÌ NÓ RẤT DỄ THAY ĐỔI
        By loginMenu = By.xpath("//button[text()='Đăng nhập']");
        WebElement loginElement = driver.findElement(loginMenu);
        loginElement.click();

//        B6: Tìm chỗ nhập email và nhập email
//        <input type="text" id="email" name="email" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập tài khoản" value="">
        By emailInput = By.id("email");
        WebElement emailInputElement = driver.findElement(emailInput);
        emailInputElement.sendKeys("admin@gmail.com");

//        B7: Tìm chỗ nhập password và nhập password
//        <input type="password" id="password" name="password" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập mật khẩu" value="">
        By passwordInput = By.id("password");
        WebElement passwordInputElement = driver.findElement(passwordInput);
        passwordInputElement.sendKeys("123456");

//        B8: Tìm nút đăng nhập và nhấn nó
//        <button type="submit" class="py-2 px-5 bg-black ml-5 text-white rounded-md hover:bg-opacity-70 duration-500">Đăng nhập</button>
        By loginBtn = By.xpath("//button[@type='submit' and text()='Đăng nhập']");
        WebElement loginBtnElement = driver.findElement(loginBtn);
        loginBtnElement.click();



//      Vì selenium chạy rất nhanh
//        => Muốn dừng lại để xem kết quả
//        => Dùng Thread.Sleep()
        Thread.sleep(3000);

//        Bước cuối: Tắt trình duyệt
        driver.quit();
    }

    public static void register() throws InterruptedException {
//        B1: Tạo môi trường chrome
        WebDriver driver = new ChromeDriver();
//        B2: Setup môi trường chrome: Chỉnh maximize() màn hình
        driver.manage().window().maximize();
//        B3: Mở trang web
        driver.get("https://demo5.cybersoft.edu.vn");

//        B4: Click vào icon user
        Thread.sleep(3000);
//        Tìm theo xpath
//        By avatar = By.xpath("//img[@src=\"https://cdn-icons-png.flaticon.com/512/6596/6596121.png\"]");
//        Tìm theo class name
        By avatar = By.className("h-10");

//        Cần có đối tượng để tìm thẻ trên HTML dựa vào địa chỉ
//        WebElement để đại diện cho thẻ HTML
        WebElement avatarElement = driver.findElement(avatar);
        avatarElement.click();

//        B5: Tìm và click Click vào nút Đăng ký
//        <button class="block text-center px-5 w-full rounded py-2 text-sm text-gray-700 hover:bg-gray-300 ">Đăng ký</button>
        By registerMenu = By.xpath("//button[text()='Đăng ký' and contains(@class, 'text-center')]");
        WebElement registerMenuElement = driver.findElement(registerMenu);
        registerMenuElement.click();


//        B6: Điềm email vào ô input email


//        Vì selenium chạy rất nhanh
//        => Muốn dừng lại để xem kết quả
//        => Dùng Thread.Sleep()
        Thread.sleep(3000);
//        Bước cuối: Tắt trình duyệt
        driver.quit();
    }


    public static void main(String[] args) throws InterruptedException {
//        login();
        register();
    }
}