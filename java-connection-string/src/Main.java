import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> arr = List.of(4, 1, 5, 8, 3);
//        bai1: dem so phan tu
        System.out.println(arr.size());
//        bai2: muon lay phan tu
        System.out.println(arr.get(0));
//        bai3: kiem tra xem phan tu co nam trong arr khong
        System.out.println(arr.contains(5));
//        bai4: lay 1 nhom cac phan tu co trong arr
        System.out.println(arr.subList(1, 3));

//        them, xoa, sua, hien thi => dung ArrayList vi List.of khong the sua gia tri cua array
        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
//        Xoa
        list.remove(0);// xoa phan tu dau tien cua mang
        System.out.println(list);
        list.remove(Integer.valueOf(2));// vi so 2 khong phai laf object nen phai convert ve object Integer
        System.out.println(list);
//        xoa theo dieu kien cho truoc
//        x -> x % 2 == 0 :  lamdba fuction
        list.removeIf(x -> x % 2 == 0);
        System.out.println(list);

//        sua:
//        tham so1: index cua phan tu muon sua
//        tham so2: gia tri (value) moi
        list.set(0, 4);
        System.out.println(list);

//        sort, tim kiem
        Collections.sort(list);//default sap xep tang dan
        System.out.println(list);
        Collections.sort(list, Collections.reverseOrder());// sort giam dan
        System.out.println(list);
//        luu y: dung Collections.sort se lam thay doi thu tu phan tu cua mang
//        con muon giu lai arr goc thi dung stream
        List<Integer> copyarr = list.stream(). sorted(). toList();
        System.out.println("Mang goc la" + list);
        System.out.println("Mang sau khi sort" + copyarr);

//        xu li chuoi
//        String: khong the sua du lieu
//        StringBuilder: co the sua du lieu
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.length());//dem ki tu
        System.out.println(sb.charAt(0));//lay ki tu thu 0 trong chuoi
        System.out.println(sb.substring(0, 5));// cat chuoi, lay chuoi tu vi tri 0 den 4 (5 ki tu)
//        tham so1: index bat dau tu ki tu
//        tham so2: lay bao nhieu ki tu
//        luu y: neu k truyen tham so thu2 thi se lay tu index den het
        System.out.println(sb.substring(0));
        System.out.println(sb.substring(6));

//        in hoa, in thuong => convert to string
        String str = sb.toString();
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

//        so sanh chuoi:
//        equals: phan biet hoa thuong
//        equalsEgnoreCase: khong phan biet hoa thuong
//        =>  trong automationtest dung kha nhieu, dung trong truong hop test nhieu data
        System.out.println(str.equalsIgnoreCase("hello world"));
        System.out.println(str.equals("hello world"));

    }
}