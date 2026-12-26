import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    System.out.println("Hello world");
    System.out.println("Tôi tên là Tam");
    System.out.println("Toi hoc khoa automation");
    int soTestCase = 10;
        String hoTen = "bui thi thanh tam";
        double thoiGian = 10.5;
        boolean isTrue = true;
        System.out.println(soTestCase);
        System.out.println(hoTen);
        System.out.println(thoiGian);
        System.out.println(isTrue);

//        ep kieu
                int a = (int) 10.5;
                int timeout = Integer.parseInt("100");
                String num = String.valueOf(10);

//                hang so- bien luu gia tri khong doi: BASE_URL, TIMEOUT, TOKEN, USERNAME,...
            final String BASE_URL = ("https://login.cybersoft.edu.vn");

//            in: chuot - 15000 - true
        String tenSanPham = "chuot";
        int giaSanPham = 15000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + "-" + giaSanPham + "-" + isThanhToan);

//        in: ban phim - 200000 - false
        String tenSanPham2 = "ban phim";
        int giaSanPham2 = 200000;
        boolean isThanhToan2 = false;
        System.out.println(tenSanPham2 + "-" + giaSanPham2 + "-" + isThanhToan2);

//
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi ban nhap so tuoi ");
        int soTuoi = Integer.parseInt(scanner.nextLine());
        System.out.println(soTuoi);
        System.out.println("Moi ban nhap ho ten ");
        String hoTen3 = scanner.nextLine();
        System.out.println(hoTen3);
//        toan tu
        int num3 = 10;
        int num4 = 20;
        int sum = num3 + num4;
        System.out.println("Tong hai so la " + sum);
        System.out.println("Tong hai so la " + (num3 + num4));
//        num3 +=1 -> num3 +1
//        num3 += 10 -> num3 + 10
//        num3 ++ -> num3 + 1
        int num5 = 10;
        int num6 = num5++;
//        gan gia tri num5 cho num6 sau do num5 tang them 1 don vi
        System.out.println(num5);
        System.out.println(num6);
        int num7 = 10;
        int num8 = ++num7;
//        tang gia tri num7 sau do moi gan cho num8
        System.out.println(num7);
        System.out.println(num8);

    }

}