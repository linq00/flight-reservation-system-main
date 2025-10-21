

import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AirportWelcome.displayWelcome("WAW (Warszawa)");
        Flight.ChooseKindOfFlight();

        Scanner sc = new Scanner(System.in);
        String kind = sc.nextLine();
if(kind.equals("k")){
    // Lot Krajowy
    DomesticFlight lotKrajowy1 = new DomesticFlight("LO3801", "Gdańsk", "2025-10-25", 100);
    System.out.println(lotKrajowy1);

//    System.out.println("numer lotu: " + lotKrajowy1.number);
//    System.out.println("do: " + lotKrajowy1.destination);
//    System.out.println("data lotu: " + lotKrajowy1.date);

    // потом
//    System.out.println("wolne miejsca: " +lotKrajowy1.availableSeats);
    System.out.println("**\n");
    //потом сделаю
//    lotKrajowy1.printRules();

} else if (kind.equals("e")) {
    // Lot Międzynarodowy
    InternationalFlight lotMiedzynarodowy1 = new InternationalFlight("AF1209", "Paris", "2025-10-30", 200);
    System.out.println("numer lotu: " + lotMiedzynarodowy1.number);
    System.out.println("do: " +lotMiedzynarodowy1.destination);
    System.out.println("data lotu: " +lotMiedzynarodowy1.date);
//    System.out.println("wolne miejsca: " +lotMiedzynarodowy1.availableSeats);
    System.out.println("**\n");

} else if (kind.equals("c")) {
    CharterFlight CzarterowyLot1= new CharterFlight("///", "///", "//-//-//", 50, 50);

    CzarterowyLot1.CreateCharterNumber(CzarterowyLot1.number);
    System.out.println("numer lotuobj: " + CzarterowyLot1.number);
    System.out.println("\n");

    CzarterowyLot1.CreateCharterDestination(CzarterowyLot1.destination);
    System.out.println("destination lotuobj: " + CzarterowyLot1.destination);
    System.out.println("\n");

    CzarterowyLot1.CreateCharterDate(CzarterowyLot1.date);
    System.out.println("date lotuobj: " + CzarterowyLot1.date);
    System.out.println("\n");

}else {
    System.out.println("nie wybrano kategorii");
}

        //написать этот метод
//        lotMiedzynarodowy.checkDocument();

        
        // Lot Czarterowy na razie kommit
//        Flight flight = new Flight("LOT222", "Paris", "2025-01-10", 3);
//        System.out.println("Numer lotu: " + flight.getFlightNumber());
//        System.out.println("Cel: " + flight.getDestination());
//        System.out.println(("Data: " + flight.getDate()));
    }
}

//списки летов сделать типо доступный леты
