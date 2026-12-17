package zad1;

public class Employee extends Person{
    public int salary;

    public Employee(String firstName, String lastName){
        super(firstName,lastName);

    }
    public Employee(String firstName, String lastName, int salary){
        super(firstName,lastName);
    }

    public void wypisz(){
        System.out.println(this.getFirstName());
        System.out.println(this.getLastName());

    }

}
