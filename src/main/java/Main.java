import java.util.*;

public class Main {

    public static void main(String[] args) {

        Car car1 = new Car(1, "BMW", 2018);
        Car car2 = new Car(2, "Audi", 2020);
        Car car3 = new Car(3, "Toyota", 2016);
        Car car4 = new Car(1, "BMW", 2018);

        System.out.println("ARRAYLIST");

        ArrayList<Car> arrayList = new ArrayList<>();

        arrayList.add(car1);
        arrayList.add(car2);
        arrayList.add(car3);
        arrayList.add(car4);

        for (Car car : arrayList) {
            System.out.println(car);
        }

        System.out.println("\nLINKEDLIST");

        LinkedList<Car> linkedList = new LinkedList<>();

        linkedList.add(car1);
        linkedList.add(car2);
        linkedList.addFirst(car3);

        for (Car car : linkedList) {
            System.out.println(car);
        }

        System.out.println("\nHASHSET");

        HashSet<Car> hashSet = new HashSet<>();

        hashSet.add(car1);
        hashSet.add(car2);
        hashSet.add(car3);
        hashSet.add(car4);

        for (Car car : hashSet) {
            System.out.println(car);
        }

        System.out.println("\nSORTED ARRAYLIST");

        Collections.sort(arrayList);

        for (Car car : arrayList) {
            System.out.println(car);
        }

        System.out.println("\nTREESET");

        TreeSet<Car> treeSet = new TreeSet<>();

        treeSet.add(car1);
        treeSet.add(car2);
        treeSet.add(car3);
        treeSet.add(car4);

        for (Car car : treeSet) {
            System.out.println(car);
        }

        System.out.println("\nTREEMAP");

        TreeMap<Integer, Car> treeMap = new TreeMap<>();

        treeMap.put(car1.getId(), car1);
        treeMap.put(car2.getId(), car2);
        treeMap.put(car3.getId(), car3);

        for (Map.Entry<Integer, Car> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nQUEUE");

        Queue<Car> queue = new LinkedList<>();

        queue.offer(car1);
        queue.offer(car2);
        queue.offer(car3);

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

        System.out.println("\nPRIORITYQUEUE");

        PriorityQueue<Car> priorityQueue = new PriorityQueue<>();

        priorityQueue.add(car1);
        priorityQueue.add(car2);
        priorityQueue.add(car3);

        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }
    }
}