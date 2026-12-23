package com.practice.creationalpatterns.builder;
// real time approach
public class Emp {

    private int id;
    private String name;
    private double salary;

    public Emp(EmpBuilder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.salary = builder.salary;
    }

    public static class EmpBuilder {
        private int id;
        private String name;
        private double salary;

        public EmpBuilder setId(int id) {
            this.id = id;
            return this;
        }

        public EmpBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public EmpBuilder setSalary(double salary) {
            this.salary = salary;
            return this;
        }

        public Emp build(){
            return new Emp(this);
        }
    }


    @Override
    public String toString() {
        return "Emp{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
