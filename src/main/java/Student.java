public class Student extends Person{
    int freshman = 1;
    int sophomore = 2;
    int junior = 3;
    int senior = 4;

    private int status;

    Student(String name, String address, int phoneNumber, String emailAddress, int status) {
        super(name, address, phoneNumber, emailAddress);
        this.status = status;
    }

    public int getStatus(){
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    String stats = "lll";
    public void statusGiver(int status){
        if (status == 1) stats = "Freshman";
        else if (status == 2) stats = "Sophomore";
        else if (status == 3) stats = "Junior";
        else if (status == 4) stats = "Senior";
    }
    public String toString(){
        return "Person: " + name + "\nAdress: " + address +
                "\nPhone Number: " + phoneNumber + "\nEmail Address: " + emailAddress +
                "\nStatus: " + stats;
    }
}
