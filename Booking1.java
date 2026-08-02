import java.util.*;

abstract class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    public abstract void displayTicket();
}

class Passenger extends Person {
    private String source, destination, ticketClass;
    private int fare;

    Passenger(String name, int age, String source,
              String destination, String ticketClass, int fare) {
        super(name, age);
        this.source = source;
        this.destination = destination;
        this.ticketClass = ticketClass;
        this.fare = fare;
    }

    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getTicketClass() { return ticketClass; }
    public int getFare() { return fare; }

    @Override
    public void displayTicket() {
        System.out.println("\nPassenger : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println("Route : " + source + " -> " + destination);
    }
}

public class FlightBookingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> fareMap = new HashMap<>();
        fareMap.put("Chennai-Dubai", 100000);
        fareMap.put("Chennai-Singapore", 80000);
        fareMap.put("Chennai-London", 150000);
        fareMap.put("Mumbai-Dubai", 90000);
        fareMap.put("Mumbai-London", 140000);

        System.out.println("WELCOME TO FLIGHT BOOKING SYSTEM");
    }
}