package day6;

public class Program {
    //Abstraction
    //Exercise 6 
    public static void main(String[] args) {
        VietNamPhone phone1 = new VietNamPhone();
        phone1.insertContact("Dung","1");
        phone1.insertContact("Huy","2");
        phone1.insertContact("Huy", "3");
        phone1.removeContact("Huy");
        phone1.updateContact("Dung", "5");
        phone1.searchContact("Dung");
    
    }

}
