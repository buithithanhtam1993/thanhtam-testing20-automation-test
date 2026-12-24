//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        vòng lặp: while, for (khuyên dùng cho auto test), do....while
//        b1: điều kiên bắt đầu vòng lập
//        b2: điều kiện kết thúc vòng lập(quan trong)
//        b3: bước nhảy để tiến tói điều kiện dừng (quan trọng)
//        for(<điều hiện bát đầu>; <điều kiện dừng>; <bước nhảy>){
//        code ở đây}
//        bài1: in cái số từ 1->50
//        co biến (i) để chạy xuyên suốt vòng lâp
//        b1: điều kiẹn bắt đầu vòng lập: i=1
//        b2: điều kiện dừng: i<=50
//        b3: bước nhảy: i=i+1 ->i=i++
//        for(int i = 1; i <=5 0; i++) {}
//        tạo function cho bài 1
        inSo1Den50();
        tongSoChanTu1Den100();

    }
    public static void inSo1Den50(){
        System.out.println("in các số từ 1 đến 50");
        for (int i = 1; i <= 50; i++) {
            System.out.println(i);
        }
    }

//    bài2: tính tổng các số chẵn từ 1 đến 100
    public static void tongSoChanTu1Den100() {
        int sum = 0;
        for (int i = 2; i <= 100; i += 2) {
            sum += i;
        }
        System.out.println("Tổng số chẵn 1 đến 100: " + sum);
    }
}