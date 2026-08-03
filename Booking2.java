public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    HashMap<String, Integer> fareMap = new HashMap<>();
    fareMap.put("Chennai-Dubai", 100000);
    fareMap.put("Chennai-Singapore", 80000);
    fareMap.put("Chennai-London", 150000);
    fareMap.put("Mumbai-Dubai", 90000);
    fareMap.put("Mumbai-London", 140000);

    ArrayList<Passenger> passengers = new ArrayList<>();

    System.out.print("Enter Number of Passengers: ");
    int n = sc.nextInt();
    sc.nextLine();

    int totalFare = 0;

    for (int i = 1; i <= n; i++) {

        System.out.println("\nPassenger " + i);

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Source: ");
        String source = sc.nextLine();

        System.out.print("Destination: ");
        String destination = sc.nextLine();

        String route = source + "-" + destination;

        if (!fareMap.containsKey(route)) {
            System.out.println("Route Not Available!");
            i--;
            continue;
        }

        System.out.print("Class (First/Economy): ");
        String ticketClass = sc.nextLine();

        int fare = fareMap.get(route);

        if (ticketClass.equalsIgnoreCase("First"))
            fare += 20000;

        passengers.add(new Passenger(name, age, source,
                destination, ticketClass, fare));

        totalFare += fare;
    }