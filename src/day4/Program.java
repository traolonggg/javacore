package day4;
public class Program {
    public static void main(String[] args) {
        // float account1 = 5240.5f;
        // float account2 = 10970.055f;
        // int luong = (int)account1;
        // int luong1 = (int)account2;
        // System.out.println(luong);
        // System.out.println(luong1);
        // System.out.println(chia(10,0));
//Thuoc tinh trong class se co gia tri mac dinh, bien thi khong co
        // int x;
        // Student student = new Student();
        // student.age = 10;
        // int[] array = new int[5];
        // for (int i = 0;i< array.length; i++) {
        //     System.out.println(array[i]);
        //     array[i] = 5;
            // System.out.println(array[i]);
            //equal dung de so sanh doi tuong, con == dung de so sanh bien
        // Boolean x1 = false;
        // System.out.println(x1);
        Student[] students = new Student[5];
        for (int i = 0;i < students.length; i++ ) {
            students[i] = new Student();
            students[i].age = i;


        }
        for (int j = 0; j<students.length; j++) {
            System.out.println("Tuoi cua nguoi thu" + (j+1) + " la " + students[j].age );
        }

        }

        public static float chia(int a,int b) {
            if ( b==0) {
                System.out.println("Error");
                return 0;//tra ve 0 vi cac lenh sau vo nghia
            }
            return (float) a/b;
        }
    
}

