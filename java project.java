import java.util.*;

class Country {
    String name;
    int days;
    int travelCost;
    int stayCost;
    int eventCost;
    List<String> visitingPlaces;
    List<String> dailyEvents;

    Country(String name, int days, int travelCost, int stayCost, int eventCost) {
        this.name = name;
        this.days = days;
        this.travelCost = travelCost;
        this.stayCost = stayCost;
        this.eventCost = eventCost;
        this.visitingPlaces = new ArrayList<>();
        this.dailyEvents = new ArrayList<>();
    }

    void addDailyEvent(int day, String event) {
        while (dailyEvents.size() < day) dailyEvents.add("");
        dailyEvents.set(day - 1, event);
    }

    void addVisitingPlace(int day, String place) {
        while (visitingPlaces.size() < day) visitingPlaces.add("");
        visitingPlaces.set(day - 1, place);
    }
}

class Traveler {
    String name;
    int numTravelers;

    Traveler(String name, int numTravelers) {
        this.name = name;
        this.numTravelers = numTravelers;
    }
}

public class TravelSimulation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Country> packages = createPackages();
        boolean continueTravel = true;

        while (continueTravel) {
            System.out.println("Available Packages 🌍");
            for (int i = 0; i < packages.size(); i++) {
                System.out.println((i+1) + ". " + packages.get(i).name);
            }

            System.out.print("\nEnter the country you want to visit: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice < 1 || choice > packages.size()) {
                System.out.println("Invalid choice!");
                continue;
            }

            Country selectedCountry = packages.get(choice - 1);

            System.out.print("\nEnter number of travelers: ");
            int numTravelers = sc.nextInt();
            sc.nextLine(); // consume newline
            Traveler traveler = new Traveler("Subhashree", numTravelers);

            int perHeadCost = selectedCountry.travelCost + selectedCountry.stayCost + selectedCountry.eventCost;
            int totalCost = perHeadCost * traveler.numTravelers;

            System.out.println("\n" + selectedCountry.name + " 🇯🇵");
            System.out.println("Trip Duration: " + selectedCountry.days + " Days");
            System.out.println("Travel Cost per Head: ₹" + selectedCountry.travelCost);
            System.out.println("Stay Cost per Head: ₹" + selectedCountry.stayCost);
            System.out.println("Event Cost per Head: ₹" + selectedCountry.eventCost);
            System.out.println("Total Cost per Head: ₹" + perHeadCost);
            System.out.println("Total Cost for " + traveler.numTravelers + " Travelers: ₹" + totalCost);

            System.out.println("\nStarting " + selectedCountry.name + " Trip 🌴\n");

            for (int day = 1; day <= selectedCountry.days; day++) {
                System.out.println("Day " + day + ": " + selectedCountry.dailyEvents.get(day - 1));
                System.out.println("Visited Place: " + selectedCountry.visitingPlaces.get(day - 1) + "\n");
            }

            System.out.println("Trip Summary:");
            System.out.println("Total Days: " + selectedCountry.days);
            System.out.println("Countries Visited: [" + selectedCountry.name + "]");
            System.out.print("Visiting Places: [");
            for (int i = 0; i < selectedCountry.visitingPlaces.size(); i++) {
                System.out.print(selectedCountry.visitingPlaces.get(i));
                if (i != selectedCountry.visitingPlaces.size() - 1) System.out.print(", ");
            }
            System.out.println("]");
            System.out.println("Total Cost for " + traveler.numTravelers + " Travelers: ₹" + totalCost);
            System.out.println("Number of Travelers: " + traveler.numTravelers);

            // Ask if user wants to travel another country
            System.out.print("\nDo you want to visit another country? (yes/no): ");
            String response = sc.nextLine().trim().toLowerCase();
            if (!response.equals("yes")) {
                continueTravel = false;
                System.out.println("\nThank you for using our Travel Simulation! Have a safe journey! ✈🌏");
            }
            System.out.println(); // extra line before next iteration
        }
    }

    private static List<Country> createPackages() {
        List<Country> packages = new ArrayList<>();

        Country maldives = new Country("Maldives", 5, 40000, 30000, 10000);
        maldives.addDailyEvent(1, "🎉 Beach Festival"); maldives.addVisitingPlace(1, "Maldives Beach Resort 🏖");
        maldives.addDailyEvent(2, "🐠 Snorkeling Adventure"); maldives.addVisitingPlace(2, "Coral Reef Spot");
        maldives.addDailyEvent(3, "🏝 Island Tour"); maldives.addVisitingPlace(3, "Maafushi Island");
        maldives.addDailyEvent(4, "🏖 Relax at Resort"); maldives.addVisitingPlace(4, "Resort Pool");
        maldives.addDailyEvent(5, "✈ Departure"); maldives.addVisitingPlace(5, "Airport");

        Country thailand = new Country("Thailand", 4, 30000, 25000, 8000);
        thailand.addDailyEvent(1, "🎉 Songkran Festival"); thailand.addVisitingPlace(1, "Bangkok Palace 🏰");
        thailand.addDailyEvent(2, "🍜 Street Food Tour"); thailand.addVisitingPlace(2, "Chiang Mai Market");
        thailand.addDailyEvent(3, "🏝 Island Hopping"); thailand.addVisitingPlace(3, "Phi Phi Island");
        thailand.addDailyEvent(4, "✈ Departure"); thailand.addVisitingPlace(4, "Airport");

        Country singapore = new Country("Singapore", 3, 25000, 20000, 7000);
        singapore.addDailyEvent(1, "🎉 Marina Bay Festival"); singapore.addVisitingPlace(1, "Marina Bay Sands 🌇");
        singapore.addDailyEvent(2, "🌳 Garden Visit"); singapore.addVisitingPlace(2, "Gardens by the Bay");
        singapore.addDailyEvent(3, "✈ Departure"); singapore.addVisitingPlace(3, "Airport");

        Country japan = new Country("Japan", 4, 50000, 35000, 12000);
        japan.addDailyEvent(1, "🎉 Sakura Festival"); japan.addVisitingPlace(1, "Tokyo Tower 🗼");
        japan.addDailyEvent(2, "🏯 City Tour"); japan.addVisitingPlace(2, "Kyoto Temple 🏯");
        japan.addDailyEvent(3, "🍣 Food & Culture"); japan.addVisitingPlace(3, "Osaka Street Market 🍜");
        japan.addDailyEvent(4, "✈ Departure"); japan.addVisitingPlace(4, "Mount Fuji 🗻");

        Country france = new Country("France", 3, 45000, 30000, 10000);
        france.addDailyEvent(1, "🎉 Bastille Day"); france.addVisitingPlace(1, "Eiffel Tower 🗼");
        france.addDailyEvent(2, "🏰 Palace Tour"); france.addVisitingPlace(2, "Versailles Palace");
        france.addDailyEvent(3, "✈ Departure"); france.addVisitingPlace(3, "Airport");

        packages.add(maldives);
        packages.add(thailand);
        packages.add(singapore);
        packages.add(japan);
        packages.add(france);

        return packages;
    }
}