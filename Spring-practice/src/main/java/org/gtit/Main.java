package org.gtit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
/*        Tires tire = new Tires();
         Car car = new Car(tire);
*/
        ApplicationContext IOC_Container = new ClassPathXmlApplicationContext("beans.xml");
        Car carObject = (Car)IOC_Container.getBean("car-Object");
        Object object = IOC_Container.getBean("bike-Object");
        Bike bikeObject = (Bike)object;
        System.out.println( bikeObject.bikeList());// {Karishma=2005}

    }
}