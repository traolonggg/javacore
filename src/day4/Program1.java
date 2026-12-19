package day4;

import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        // Account[] array = new Account[5];
        // for (int i = 0; i < array.length; i++) {
        //     array[i] = new Account();
        //     array[i].email = "duckhuy207@gmail.com" + i;
        //     array[i].fullName = "quach duc huy" + i;
        //     array[i].id = i;
        //     System.out.println(array[i].email);
        //     System.out.println(array[i].fullName);
        //     System.out.println(array[i].id);
        // }
        //dong goi va khong dong goi
        //Exercise 3
        // Integer account = 5000;
        // float account1 = (float)account;
        // System.out.printf("%.2f",account1);
        // String chuoi = "Chuoi kekeke";
        // chuoi.contains(chuoi);
        // chuoi.charAt(0);
        // System.out.println(chuoi.startsWith("Ngu"));
        // System.out.println(chuoi.length());
        // System.out.println(chuoi.replace(" ", " Sieu dang cap"));
        // System.out.println(chuoi.equals("xin chao"));
        //  System.out.println(chuoi.equalsIgnoreCase("chuoi kekeke")); //so sanh khong quan tam hoa thuong
        //  System.out.println(chuoi.toUpperCase());
        //  System.out.println(chuoi.toLowerCase());
        // == so sanh dia chi, equals so sanh gia tri
        // Account account = new Account();
        // account.fullName = "Duc Huy";
        // System.out.println(account.hashCode());
        //Exercise 4.1 4.2
        Scanner sc = new Scanner(System.in);
        // String xauKiTu = "Day la 1 xau ki tu";

        // String xauKitu2 = " sau do duoc noi";
        // System.out.println(xauKiTu.length()); //exercise 4.1
        // System.out.println(xauKiTu.concat(xauKitu2)); //exercise 4.2
        //4.3
        // System.out.println("Moi ban nhap vao ten cua minh");
        // String a = sc.nextLine();
		// String firstCharacter = a.substring(0, 1).toUpperCase();
		// String leftCharacter = a.substring(1);
		// System.out.println("char at:"+ a.charAt(1));
		// a = firstCharacter + leftCharacter;
		// System.out.println(a);

        // sc.close();
        //4.4
        // System.out.println("Moi ban nhap vao ten cua minh");
        // String name = sc.nextLine();
        // name = name.toUpperCase();
        // for (int i =0; i<name.length();i++){
        //     System.out.println("Ki tu so " + (i+1) + " la " + name.charAt(i));
        // }
        //4.5
        // System.out.println("Moi ban nhap vao Ho cua minh");
        // String name = sc.nextLine();
        // System.out.println("Moi ban nhap vao ten");
        // String name1 = sc.nextLine();
        // System.out.println("Ho va ten day du cua ban la " + name + " " + name1);
        //4.6
    // String name;
    // String ho = "";
    // String tenDem = "";
    // String ten = "";
    // System.out.println("Moi ban nhap Ho va Ten cua minh");
    // name = sc.nextLine();
    // name = name.trim();
    //     String[] name1 = name.split(" "); //khoi tao mang chua tung phan tu chua ten duoc ngan cach boi dau space
    //     ho = name1[0];
    //     ten = name1[name1.length - 1];
    //     for (int i =1;i<= name1.length -2 ; i++) {
    //         tenDem += name1[i] + " ";
    //     }
    //     System.out.println("Ho cua ban la" + ho);
    //     System.out.println("Ten dem cua ban la" + tenDem);
    //     System.out.println("Ten cua ban la " + ten);
        Bai9();

    }

public static void Bai8() {
        String[] array = {"Java VTI", "Java anh Huan", "Java Huy"};
        for (String array1 : array) {
            if(array1.contains("Java")){
                System.out.println(array1);
            }
        }
}
public static void Bai9(){
    String[] array = {"Java", "C++","Javascript"};
    for (String array1 : array) {
        if (array1.equals("Java")){
            System.out.println(array1);
        }
    }
}}