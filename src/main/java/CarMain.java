import java.util.*;
public class CarMain {
    public static void main(String[] args) {

        Car c1 = new Car("BMW", 2020, 101);
        System.out.println(c1.hashCode());
        Car c2 = new Car("Audi", 2019, 102);
        System.out.println(c2.hashCode());
        Car c3 = new Car("Mercedes", 2021, 103);
        System.out.println(c3.hashCode());
        Car c4 = new Car("Volkswagen", 2018, 104);
        System.out.println(c4.hashCode());
        Car c5 = new Car("Toyota", 2022, 105);
        System.out.println(c5.hashCode());
        Car c6 = new Car("Honda", 2017, 106);
        System.out.println(c6.hashCode());
        Car c7 = new Car("Ford", 2023, 107);
        System.out.println(c7.hashCode());
        Car c8 = new Car("BMW", 2020, 101);
        System.out.println(c8.hashCode());
        Car c9 = new Car("BMW", 2021, 112);
        System.out.println(c9.hashCode());


        LinkedHashSet<Car> cars = new LinkedHashSet<>();
        cars.add(c1);
        cars.add(c2);
        cars.add(c3);
        cars.add(c4);
        cars.add(c5);
        cars.add(c6);
        cars.add(c7);
        cars.add(c8);
        cars.add(c9);
        printCarSet(cars);

        TreeSet<Car> cars2 = new TreeSet<>();
        cars2.add(c1);
        cars2.add(c2);
        cars2.add(c3);
        cars2.add(c4);
        cars2.add(c5);
        cars2.add(c6);
        cars2.add(c7);
        cars2.add(c8);
        cars2.add(c9);
        printCarSet(cars2);


    }
    private static void printCarSet(Set<Car> cars) {
        for (Car cars3 : cars) {
            System.out.println(cars3);
        }
        System.out.println("**************************************");
    }
}