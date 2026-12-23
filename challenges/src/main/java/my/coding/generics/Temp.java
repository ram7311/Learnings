package my.coding.generics;


// T extends Animal this is boundaries in generics it is expecting child of Animal only
public class Temp<T extends Animal> {

    T child;

    public Temp(T child){
        this.child=child;
    }

    public void childEat(){
        child.eat();
    }
}
