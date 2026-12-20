package day5;

public class Nhanvien extends Quanly {
    private String congviec;

    public Nhanvien(String name, int age, String sex, String address, String congviec) {
        super(name, age, sex, address);
        this.congviec = congviec;
    }
    
}
