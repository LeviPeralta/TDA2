import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) throws Exception {
        Deque<String> historial = new ArrayDeque<>();
        
        historial.push("https://www.google.com");
        historial.push("https://www.youtube.com");
        historial.push("https://www.github.com");

        historial.pop();
        
        System.out.println("página actual: " + historial.peek());

        historial.push("https://www.stackoverflow.com");

        System.out.println("Historial de navegacion: \n");
        for(String pagina : historial){
            System.out.println(pagina);
        }
    }
}
