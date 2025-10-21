//bookable

// nie wiem co tu ma byc, to dla przykladu(ta metoda jest we flight)
import java.util.Scanner;
public class Bookable {

    public Bookable(Flight Flight){
        boolean haveDocument;


        System.out.println("Czy posiadasz dokument: tak  nie");
        Scanner scanner = new Scanner(System.in);
        String response = scanner.nextLine();
        if(response.equals("tak")){
            haveDocument = true;
        }else{
            haveDocument = false;
        }


}






public void checkDocument( boolean haveDocument) {




}

}