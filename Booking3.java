@Override
public void displayTicket() {
    System.out.println("\nPassenger : " + getName());
    System.out.println("Age : " + getAge());
    System.out.println("Route : " + source + " -> " + destination);
    System.out.println("Class : " + ticketClass);
    System.out.println("Fare : Rs." + fare);
}
