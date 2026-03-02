public class Person {
    protected String name;
    protected String address;
    protected int phoneNumber;
    protected String emailAddress;

    Person(String name, String address, int phoneNumber, String emailAddress){
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    public String toString(){
        return "Person: " + name + "\nAdress: " + address +
                "\nPhone Number: " + phoneNumber + "\nEmail Address: " + emailAddress + "\n";
    }
}
