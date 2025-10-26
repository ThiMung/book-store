package FinalProject;

public abstract class Person {
    private String id;
    private String name;
    private int age;

    public Person(String id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return this.id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return this.age;
    }
    public abstract String displayInfo();
}