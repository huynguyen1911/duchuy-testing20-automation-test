//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Giả lập class main là class test
        BookingPage bookingPage = new BookingPage("https://demo5.cybersoft.edu.vn/");
        bookingPage.open();
        bookingPage.setPricePerNight(300000);
        bookingPage.booking(2);

//        Kiểm tra actual với expected
        int actual = bookingPage.getTotal();
        if (actual == 700000)
            System.out.println("Test passed");
        else
            System.out.println("Test failed");
    }
}