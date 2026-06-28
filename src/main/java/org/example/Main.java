package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Nhập thông tin
        System.out.print("Nhap ten khach hang: ");
        String customerName = sc.nextLine();

        System.out.print("Nhap ten san pham: ");
        String productName = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        double price = sc.nextDouble();

        System.out.print("Nhap so luong mua: ");
        int quantity = sc.nextInt();

        System.out.print("Khach co the thanh vien? (true/false): ");
        boolean member = sc.nextBoolean();

        // Tính toán
        double thanhTien = price * quantity;
        double giamGia = 0;

        if (member) {
            giamGia = thanhTien * 0.10;
        }

        double tienSauGiam = thanhTien - giamGia;
        double vat = tienSauGiam * 0.08;
        double tongThanhToan = tienSauGiam + vat;

        // Xuất kết quả
        System.out.println("\n========== HOA DON SIEU THI ==========");
        System.out.println("Khach hang      : " + customerName);
        System.out.println("San pham        : " + productName);
        System.out.println("So luong        : " + quantity);
        System.out.println("Don gia         : " + price);
        System.out.println("--------------------------------------");
        System.out.println("Thanh tien      : " + thanhTien);
        System.out.println("Giam gia (10%)  : " + giamGia);
        System.out.println("VAT (8%)        : " + vat);
        System.out.println("--------------------------------------");
        System.out.println("Tong thanh toan : " + tongThanhToan);

        sc.close();
    }
}