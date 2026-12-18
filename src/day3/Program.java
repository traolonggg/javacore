package day3;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        // Scanner scanner = new Scanner(System.in); 
        // System.out.println("Moi ban nhap vao 1 chuoi: ");
        // String chuoiNguoiDungNhapVao = scanner.next();
        // System.out.println("Java doc duoc ky tu " + chuoiNguoiDungNhapVao);
        //Nhap vao so bat ki
        // System.out.println("Moi ban nhap vao 1 so: ");
        // int so = scanner.nextInt();
        // // System.out.println("Nguoi dung vua nhap so " + so);
        // boolean checkSo = scanner.hasNextInt();
        // if (checkSo) {
        //     System.out.println("Ban vua nhap vao so " + so);
    
        // } else {
        //     System.out.println("So ban vua nhap khong dung");
        // } 
        // System.out.println("Moi ban nhap vao 3 so");
        // int i = scanner.nextInt();
        // int j = scanner.nextInt();
        // int k = scanner.nextInt();
        // System.out.println("Nguoi dung vua nhap vao 3 so " + i + " " + j + " " + k);
        // System.out.println("Moi ban nhap vao 1 so thuc");
        // double i = scanner.nextDouble();
        // double j = scanner.nextDouble();
        // System.out.println("Nguoi dung vua nhap vao so " + i + " va so " + j); 
        // System.out.println("Moi ban nhap Ho cua minh");
        // String hoNguoiDung = scanner.next();
        // System.out.println("Moi ban nhap vao ten cua minh");
        //     String tenNguoiDung = scanner.next();
        // System.out.println("Ho va ten day du cua ban la " + hoNguoiDung +" " + tenNguoiDung);
		// System.out.println("Mời bạn nhập vào Họ: ");
		// String s1 = scanner.next();

		// System.out.println("Mời bạn nhập vào Tên: ");
		// String s2 = scanner.next();

		// System.out.println("Fullname của bạn là:" + s1 + " " + s2);
        // Account account = new Account();
        // System.out.println("Moi ban nhap vao id cua minh");
        // scanner.next();
    

//  scanner.close();
//  int tongHaiSo = tinhTong(4,5);
//  System.out.println(tongHaiSo);
soChan();
soNguyen();
    }
      static int tinhTong(int a,int b) {
             int sum = a +b;
             return sum;
        }
    public static void soChan() {
        for (int i = 0; i<10; i++){
            if (i %2 ==0) {
                System.out.println(i);
            }
        }
    }
    public static void soNguyen() {
        for (int i = 0;i<10;i++) {
            System.out.println(i);
        }
    }

}
