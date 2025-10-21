
//main
import java.util.ArrayList;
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
    DomesticFlight lotKrajowy2= new DomesticFlight("LO3802", "Sopot", "2025-11-32", 100);
    DomesticFlight lotKrajowy3 = new DomesticFlight("LO3803", "Gdynia", "2026-01-01", 100);

//    ArrayList<type> nazwa = new ArrayList<nie_pamitam_co>();
    ArrayList<DomesticFlight> listOfDomesticFlights = new ArrayList<>();
    listOfDomesticFlights.add(lotKrajowy1);// Добавляет в конец
    listOfDomesticFlights.add(lotKrajowy2);
    listOfDomesticFlights.add(lotKrajowy3);// Добавляет в конец

    int punktor = 0;
    System.out.println("Dostępne loty: ");
    for (DomesticFlight DomesticFlight : listOfDomesticFlights) {
        punktor++;
        System.out.println(punktor + "." + DomesticFlight + "\n");
    }
    // потом
//    System.out.println("wolne miejsca: " +lotKrajowy1.availableSeats);
    System.out.println("**\n");
    //потом сделаю
//    lotKrajowy1.printRules();

} else if (kind.equals("e")) {

    // Lot Międzynarodowy

    InternationalFlight lotMiedzynarodowy1 = new InternationalFlight("AF1209", "Paris", "2025-10-30", 200);
    InternationalFlight lotMiedzynarodowy2 = new InternationalFlight("AF1300", "New York", "2025-11-06", 200);
    InternationalFlight lotMiedzynarodowy3 = new InternationalFlight("AF1301", "Stockholm", "2025-12-22", 200);

    ArrayList<InternationalFlight> listOfInternationalFlights = new ArrayList<>();
    listOfInternationalFlights.add(lotMiedzynarodowy1);// Добавляет в конец
    listOfInternationalFlights.add(lotMiedzynarodowy2);
    listOfInternationalFlights.add(lotMiedzynarodowy3);// Добавляет в конец

    int punktor = 0;
    System.out.println("Dostępne loty: ");
    for (InternationalFlight InternationalFlight : listOfInternationalFlights) {
        punktor++;
        System.out.println(punktor + "." + InternationalFlight + "\n");
    }


//потом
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

        Flight.ChooseOptionOfFlight();




        //+написать этот метод
//       + lotMiedzynarodowy1.checkDocument();
        Flight.CheckDocs();


    }
}


//поработать с частными летами
//обработать сидения)))) пизда мне
// мб попробовать запихнуть этот елс иф
//с кайгдом в отдельный метод
// блять еще билеты делать надо будет наверное с помощью гета в билеты данные
// наверное резервация будет связанна с частными летами


//te kommity na wszelki wypadek zostawiam
//+Lot Czarterowy na razie kommit
//        Flight flight = new Flight("LOT222", "Paris", "2025-01-10", 3);
//        System.out.println("Numer lotu: " + flight.getFlightNumber());
//        System.out.println("Cel: " + flight.getDestination());
//        System.out.println(("Data: " + flight.getDate()));


//+выписывание этого обьекта свойств простым способом
//    System.out.println("numer lotu: " + lotKrajowy1.number);
//    System.out.println("do: " + lotKrajowy1.destination);
//    System.out.println("data lotu: " + lotKrajowy1.date);
