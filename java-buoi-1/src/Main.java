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
//        phep toan logic
        int expected = 200;
        int actual = 404;
        boolean result2 = expected == actual; // false
        boolean result3 = expected != actual; // true
//        luu y: cac phep toan so sanh luon di lien condition statement va toan tu ba ngoi (ban rut gon cua if else)
//        noi nhieu dieu kien: &&. ||
//        ! : phu dinh: thuong dung lam gon code
//        if (expected == false)=> if( !expected)
//        if-else statement
//        bai1: kiem tra tinh chan le cua so nguyen
        int soNguyen = 10;
//        so chan la so chia het cho 2 => (if soNguyen % 2 == 0)
//        so le la so khong chia het cho 2 => (soNguyen % 2 != 0) hoac (soNguyen % 2 == 1)
        if (soNguyen % 2 == 0) {
            System.out.println("so " + soNguyen + " la so chan");
        } else { System.out.println("so " + soNguyen + " la so le");
        }
//        bai 2: xep loai hoc luc cua hoc sinh dua vao diem trung binh
//        9 <= diemTrungBinh <= 10 : xuat sac
//        8 <= diemTrungBinh < 9 : Gioi
//        6.5 <= diemTrungBinh < 8 : kha
//        5 <= diemTrungBinh < 6.5 : trung binh
//        diemTrungBinh < 5 : yeu
        double diemTrungBinh = 7.5;
//        cach1: If...else if...else
//        TH1: 9 -> 10: Java khong ho tro viet kieu 9 <=diemTrungBinh<=10, nen phai tach thanh 2 dieu kien va dung &&
        if (9 <= diemTrungBinh && diemTrungBinh <=10) {
            System.out.println("Xuat sac");
        } else if (8 <= diemTrungBinh && diemTrungBinh < 9) {
            System.out.println("Gioi");
        } else if (6.5 <= diemTrungBinh && diemTrungBinh <8) {
            System.out.println("Kha");
        } else if (5 <= diemTrungBinh && diemTrungBinh < 6.5){
            System.out.println("Trung Binh");
        } else {
            System.out.println("Yeu");
        }
//        Cach2: Switch case

        String browser = "chrome";
        switch (browser)  {
            case "chrome":
                System.out.println("Mời bạn dùng trình duyệt chrome");
                break;
            case "firefox":
                System.out.println("Mời bạn dùng trình duyệt firefox");
                break;
            default:
                System.out.println("Mời bạn dùng trình duyệt khác");
        }

//        bai3: tìm số lớn nhất trong 3 số nguyên
        int số1 = 5;
        int số2 = 2;
        int số3 = 10;
        int maximum = số1;
        if ( số2 > maximum) {
            maximum = số2;
        }
        if (số3 > maximum) {
            maximum = số3;
        }
        System.out.println("số"  +  maximum + "là số lớn nhất");

    }
//    viet ham
//    bai1: kiểm tra tính chẵn lẻ của số nguyên
//    input- output- process
//    input: soNguyen
//    output:
//    - true/fail: boolean,.....
//    - chỉ có thông báo k cần tính toán gì phía sau cả thì dùng void
//    process
//    if (soNguyen % 2 == 0)=> số chẵn
//    ngược lai là số
    public static void kiemTraChanLe (int soNguyen) {
        if (soNguyen % 2 == 0) {
            System.out.println( "Số này là số chẵn");
        } else {
            System.out.println(" Số này là số lẻ");
        }
//        sau đó gọi hàm phía bên hàm trên, viết như thê này : kiemTraChanLe(soNguyen);
//        không phải kiểu void thì các kiểu khác phải có: return(...);
//        Switch case
                String browser = "chrome";
        switch (browser)  {
            case "chrome":
                System.out.println("Mời bạn dùng trình duyệt chrome");
                break;
            case "firefox":
                System.out.println("Mời bạn dùng trình duyệt firefox");
                break;
            default:
                System.out.println("Mời bạn dùng trình duyệt khác");
        }
    }


}