package day6;
public abstract class Phone {
    
    public abstract void insertContact(String name, String phone);
    public abstract void removeContact(String name);
    public abstract void updateContact(String name, String newphone);
    public abstract void searchContact(String name);
    protected  Contact[] contacts = new Contact[10];
    
}
