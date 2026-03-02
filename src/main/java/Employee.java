import java.time.LocalDate;

public class Employee extends Person{
    private String office;
    private int salary;
    private String dateHired;

    Employee(String name, String address, int phoneNumber, String emailAddress) {
        super(name, address, phoneNumber, emailAddress);
    }

    public String getOffice(){
        return office;
    }

    public void setOffice(String office) {
        this.office = office;
    }

    public int getSalary(){
        return salary;
    }

    public void setSalary(int salary){
        this.salary = salary;
    }

    public String getdateHired(){
        return dateHired;
    }

    public void setDateHired(String dateHired){
        this.dateHired = dateHired;
    }
}
