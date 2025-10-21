//AirportWelcome
import java.util.Scanner;

public class AirportWelcome {
    public static void displayWelcome(String airportName) {
        System.out.println("\n**");
        System.out.println("             WITAMY W NASZYM LOTNISKU!            ");
        System.out.println("        System Rezerwacji Lotów: " + airportName);
        System.out.println("**\n");
    }

    public static void displayFlightStatus(Flight flight) {
        System.out.println("--- DANE LOTU ---");
        System.out.println("Numer lotu: " + flight.getFlightNumber());
        System.out.println("Cel: " + flight.getDestination());
        System.out.println("Data: " + flight.getDate());
        System.out.println("-----------------");
    }



}