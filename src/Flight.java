//flight
import java.util.Scanner;


public class Flight {
    protected String number;
    protected String destination;
    protected String date;
    protected int availableSeats;
    protected int totalSeats;


    public Flight(String number, String destination, String date, int availableSeats, int totalSeats) {
        this.number = number;
        this.destination = destination;
        this.date = date;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats; // na poczatku wolne miejsca
    }
    @Override
    public String toString() {
        return "flight{number='" + number + "', destination=" + destination + ", date=" + date + "}";
    }
    //обработать
    //  zmienia liczbę dostępnych miejsc
    public void updateSeats(int change) {
        this.availableSeats += change;
    }

    //хз че с этим надо подумать
//    public void IsFlightExsist(Flight flight){
//        if(flight == null){
//            System.out.println("Flight is null");
//        }else{
//            getFlightNumber();
//        }
//    }


    public static void ChooseKindOfFlight(){
        System.out.println("**\n");
        System.out.println("Wybierz opcję: ");
        System.out.println("Loty w ramach Kraju (k) ");
        System.out.println("Loty po Europie (e) ");
        System.out.println("Loty charterowe (c) ");
        System.out.println("**\n");

    }

    public static void ChooseOptionOfFlight(){
        System.out.println("**\n");
        System.out.println("Wybierz pasujący lot(1 2 3): ");
        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine();
        //потом
// if(!choice.equals(null)){
//     Flight.
//
// }
        System.out.println("**\n");
    }

    public static void CheckDocs(){
        boolean haveDocument;
        System.out.println("Czy posiadasz dokument: tak  nie");
        Scanner scanner = new Scanner(System.in);
        String response = scanner.nextLine();
                if(response.equals("tak")){
                    System.out.println("lataj");
            haveDocument = true;
        }else{
                    System.out.println("nieatety nie możesz lecieć");
            haveDocument = false;
        }
    }




//    public void ShowFlight(){}

    public String getBasicInfo() {
        return "Lot " + number + " do " + destination + ", wolne: " + availableSeats;
    }

    //gettery
    public String getFlightNumber() {
        System.out.println(number);
        return number;
    }
    public void setFlightNumber(String number) {
        this.number = number;
    }
    public String getDestination() {
        return  destination;
    }
    public String getDate() {
        return  date;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    public int getTotalSeats() {
        return totalSeats;
    }
    //settery
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public void setDate(String date) {
        this.date = date;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

}




// enkapsulacja - prywatne pole/gettery/settery, nie mozna nadpisac obiektu
// Getter (metoda pobierająca) zwraca wartość pola,
//setter (metoda ustawiająca) pozwala na jej zmianę
