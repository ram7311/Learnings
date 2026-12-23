package my.coding.questions_faced_in_interviews;

import java.util.Objects;

// customised equals, hashcode methods
public class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o){
        if(o == null) return false;

        if(o instanceof Employee e){
           return e.id == this.id;
        }
        return false;
    }

    @Override
    public int hashCode(){
        return this.id;
        // return Objects.hash(id);
    }
}
