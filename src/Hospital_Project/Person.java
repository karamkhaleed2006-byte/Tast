package Hospital_Project;

public abstract class Person {
    private String Id;
    private String Name;
    private int Age;

    public Person() {
    }

    public Person(String id, String name, int age) {
        Id = id;
        Name = name;
        Age = age;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    public void displayDetails(){
        System.out.println("The ID is "+Id);
        System.out.println("The Name is "+Name);
        System.out.println("The Age is "+Age);
    }
}
