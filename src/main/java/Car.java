public class Car implements Comparable<Car>, Serviceable {

    private int id;
    private String brand;
    private int year;

    public Car(int id, String brand, int year) {
        this.id = id;
        this.brand = brand;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    @Override
    public void service() {
        System.out.println(brand + " обслуговується на СТО");
    }

    @Override
    public int compareTo(Car other) {
        return this.brand.compareTo(other.brand);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Car car = (Car) obj;

        return id == car.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", year=" + year +
                '}';
    }
}