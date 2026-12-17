package day2;

import day2.Position.PositionName;

public class Program {
    public static void main(String[] args) {
        Department phongbanIT = new Department();
        Department phongbanSale = new Department();
        Department phongbanKeToan = new Department();
        phongbanKeToan.departmentId = 3;
        phongbanKeToan.departmentName = "Phong ban Ke Toan";
        phongbanSale.departmentId = 2;
        phongbanSale.departmentName = "Phong ban sale";
        phongbanIT.departmentId = 1;
        phongbanIT.departmentName = "Phong ban IT";
        Position truongPhong = new Position();
        truongPhong.id = 10;
        truongPhong.name = PositionName.Dev;
        Account dauTien = new Account();
        dauTien.department = phongbanIT;
        dauTien.position = truongPhong;
        dauTien.fullName = "DucHuy";
        Account thuHai = new Account();
        thuHai.department = phongbanIT;
        thuHai.position = truongPhong;
        thuHai.fullName = "LamTung";
        if (dauTien.department == null) {
            System.out.println("Nhan vien nay chua co phong ban");
        } else {
            System.out.println("Phong ban cua nhan vien nay la " + dauTien.department.departmentName);
        }
        if (dauTien.group == null) {
            System.out.println("Nhan vien nay chua co group");
        } else {
            int demGroup = dauTien.group.length ;
            if (demGroup == 1 || demGroup == 2 ) {
                System.out.println("Group cua nhan vien nay la Java fresher, C# fresher");
            }
            if (demGroup == 3) {
                System.out.println("Nhan vien nay la nguoi quan trong, tham gia nhieu group");
            }
            if (demGroup == 4){
                System.out.println("Nhan vien nay la nguoi hong chuyen, tham gia tat ca cac group");
            }
        }
        //Question 3 :
        System.out.println(dauTien.department ==null ? "Nhan vien nay chua co phong ban" : "Phong ban cua nhan vien nay la " + dauTien.department.departmentName);
        //Question 4 :
        System.out.println(dauTien.position.name == PositionName.Dev ? "Day la Developer" : "Nguoi nay khong phai developer");
        Account[] account = {dauTien,thuHai};
        for (int i =0; i< account.length;i++) {
            System.out.println("Thong tin account thu " + i + " " + "la");
            System.out.println("Ten " + account[i].fullName);
            System.out.println("Phong ban " + account[i].department.departmentName);
        }
        Department[] cacPhongban = {phongbanIT,phongbanSale,phongbanKeToan};
        for (int i = 0; i<cacPhongban.length; i++) {
            System.out.println("Thong tin department thu " + i + " la: ");
            System.out.println("Id " + cacPhongban[i].departmentId);
            System.out.println("Name " + cacPhongban[i].departmentName);
        }
        for (int i = 1;i <= cacPhongban.length;i++) {
          if ( i != 2) {
            System.out.println("Thong tin department thu " + i + " la: ");
            System.out.println("Id " + cacPhongban[i-1].departmentId);
            System.out.println("Name " + cacPhongban[i-1].departmentName);
          }
        }
        
    }
}