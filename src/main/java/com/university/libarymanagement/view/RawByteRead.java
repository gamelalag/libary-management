package com.university.libarymanagement.view;

import java.io.FileInputStream;

public class RawByteRead {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("data.bin")) {
            int b;
            System.out.print("Dữ liệu thô (từng byte): ");
            while ((b = fis.read()) != -1) {
                // Nó chỉ đọc được từng con số từ 0-255 (giá trị của 1 byte)
                System.out.print(b + " ");
            }
            // Kết quả: Bạn thấy 4 con số rời rạc, không biết chúng hợp lại thành số mấy!
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
