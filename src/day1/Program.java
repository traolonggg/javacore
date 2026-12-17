package day1;

import java.time.LocalDate;
import java.util.Date;

import day1.Position.PositionName;

public class Program {
    public static void main(String[] args) throws Exception {
        Department department = new Department();
        department.departmentId = 10;
        department.departmentName = "IT";
        Position position = new Position();
        position.id = 7;
        position.name = PositionName.Dev ;
        Account account = new Account();
        account.id = 10;
        account.createDate = LocalDate.now();
        account.department = department;
        account.position = position;
        account.email = "duckhuy207@gmail.com";
        account.fullName= "QuachDucHuy";
        account.userName = "duckhuy";
        System.out.println("Account co username " + account.userName + " voi email la " + account.email + " co id bang " + account.id ); 
    }
}
