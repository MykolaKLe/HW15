import java.util.*;

public class Car implements Comparable<Car> {
    private String model;
    private int year;
    private int regNumber;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(int regNumber) {
        this.regNumber = regNumber;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", year=" + year +
                ", regNumber=" + regNumber +
                '}';
    }

    public Car(String model, int year, int regNumber) {
        super();
        this.model = model;
        this.year = year;
        this.regNumber = regNumber;





    }

    @Override
    public int compareTo(Car other) {
        int res = this.model.compareToIgnoreCase(other.model);

        if (res == 0) {
            res = Integer.compare(this.year, other.year);
        }

        if (res == 0) {
            res = Integer.compare(this.regNumber, other.regNumber);
        }

        return res;
    }

    }

