package buoi5.baitap;

import java.util.Random;
import java.util.Scanner;

public class baithuchanh4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Nhập độ dài n (1 <= n <= 1000): ");
        int n = sc.nextInt();

        if (n < 1 || n > 1000) {
            System.out.println("Giá trị n không hợp lệ");
            sc.close();
            return;
        }

        String kyTu = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder maNgauNhien = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int viTri = random.nextInt(kyTu.length());
            maNgauNhien.append(kyTu.charAt(viTri));
        }

        System.out.println("Chuỗi ngẫu nhiên: " + maNgauNhien.toString());

        sc.close();
    }
}
