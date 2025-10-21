//klasa dziedzicząca
public class InternationalFlight extends Flight{
            public InternationalFlight(String number, String destination, String date, int totalSeats) {
            super(number, destination, date, totalSeats, totalSeats); //wywolanie konstruktora klasy nadrzednej flight



        }


}
