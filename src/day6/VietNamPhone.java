package day6;
public class VietNamPhone extends Phone {

    public void insertContact(String name, String phone) {
        if (name == null || phone == null) {
            System.out.println("Du lieu khong hop le");
            return;
        }
        if ("".equals(name) || "".equals(phone) ){
            System.out.println("Du lieu khong hop le");
            return;
        }
        Contact contact = new Contact(name,phone);
        for (int i = 0;i < contacts.length; i++) {
            if (contacts[i] == null) {
                contacts[i] = contact;
                return;
            }
        }
    System.out.println("Khong con cho trong de them");
    }
    public void removeContact(String name){
        if (name == null || "".equals(name)) {
            System.out.println("Khong co contact de xoa");
            return;
        }
        for (int i = 0; i < contacts.length; i++) {
            if (contacts[i] != null && name.equals(contacts[i].getName())) {
                contacts[i] = null;
            }
        }
    } 
    public void updateContact(String name,String newphone) {
        if (name == null || newphone == null) {
            System.out.println("Du lieu khong hop le");
            return;
        }
        if ("".equals(name) || "".equals(newphone)) {
            System.out.println("Du lieu khong hop le");
            return;
        }
        for (int i = 0; i < contacts.length; i++) {
            if (contacts[i] != null && name.equals(contacts[i].getName())) {
                contacts[i].setPhone(newphone);
            }
        }
    }
    public void searchContact(String name) {
        if (name == null || "".equals(name)) {
            System.out.println("Du lieu khong hop le");
            return;
        }
        for (int i = 0; i < contacts.length; i++) {
            if (contacts[i] != null && name.equals(contacts[i].getName())) {
                System.out.println(contacts[i].getPhone());
            }
        }
    }
}