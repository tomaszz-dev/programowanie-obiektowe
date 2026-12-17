package demo;


public class Person {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age){
        setAge(age);
        setFirstName(firstName);
        setLastName(lastName);
    }

    @Override
    public String toString(){
        return "Person "+ this.firstName + " " + this.lastName +", Age: " + this.age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Person)){
            return false;
        }
        if (((Person) o).firstName.equals(this.firstName)
                && ((Person) o).lastName.equals(this.lastName)
                && ((Person) o).age == this.age ){
            return true;
        }
        else{
            return false;
        }
    }

    public static void main(String[] args){
        Person osoba1 = new Person("Stefek", "Kawasaki", 25);
        Person osoba2 = new Person("Cwelek", "Kawasaki", 25);
        Person osoba3 = new Person("Cwelek", "Kawasaki", 25);

        osoba3.setAge((-15));
        System.out.println(osoba1.equals(osoba2));
    }



}

