package day5;
public class Student {
    private int id;
    private String name;
    private String hometown;
    private int diemHocLuc;
    public Student(String name, String hometown) {
        this.name = name;
        this.hometown = hometown;
        this.diemHocLuc = 0;
    }
    public void setDiemHocLuc(int diemHocLuc) {
        this.diemHocLuc = diemHocLuc;
    }
    public void congThemDiem(int diemHocLuc) {
        this.diemHocLuc += diemHocLuc;
    }
    
    public void inThongTin(String name,int diemHocLuc) {
        this.diemHocLuc = diemHocLuc;
        this.name = name;
        System.out.println("Ten cua sinh vien la" + name);
        if (diemHocLuc < 4) {
            System.out.println("Yeu");
        } else if (diemHocLuc > 4 || diemHocLuc < 6) {
            System.out.println("Trung binh");
        } else if (diemHocLuc > 6 || diemHocLuc < 8) {
            System.out.println("Kha");
        } else if (diemHocLuc > 8) {
            System.out.println("Gioi");
        }
    }
    
    

}