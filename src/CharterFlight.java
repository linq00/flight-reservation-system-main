//klasa dziedzicząca CharterFlight

import java.util.Scanner;

class CharterFlight extends Flight{
    public CharterFlight(String number, String destination, String date, int availableSeats, int totalSeats) {
        super(number, destination, date, availableSeats, totalSeats);



    }
//    CharterFlight CzarterowyLot= new CharterFlight("///", "///", "//-//-//", 50, 50);

    void CreateCharterNumber(String number){
        Scanner scanner = new Scanner(System.in);

        System.out.print("number: ");
        String flightNumber = scanner.nextLine();
        setFlightNumber(flightNumber);
        System.out.println("number lotu: " + flightNumber);

    }

    void CreateCharterDestination(String destination){
        Scanner scanner = new Scanner(System.in);

        System.out.print("destination: ");
        String flightdestination = scanner.nextLine();
        setDestination(flightdestination);
        System.out.println("destination lotu: " + flightdestination);


    }

    void CreateCharterDate(String date){
        Scanner scanner = new Scanner(System.in);

        System.out.print("date: ");
        String flightdate = scanner.nextLine();
        setDate(flightdate);
        System.out.println("data lotu: " + flightdate);

    }



}

//предписатьс св во обьекта
//        System.out.print("Введите имя: ");
//        String name = scanner.nextLine();
//        obj.setName(name);