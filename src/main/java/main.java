public class main {
    public static void main(String[] args){
        Person java = new Person("java", "ascfeaf", 1245515, "wegweg");
        System.out.println(java);

        Student baxa = new Student("baxa", "afegw", 14125215, "fwfwfw", 1);
        baxa.statusGiver(baxa.getStatus());
        System.out.println(baxa);
    }
}