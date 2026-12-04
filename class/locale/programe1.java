import java.util.*;
public class programe1 {
    public static void main(String args[]){
        Locale l= new Locale("hi");
        ResourceBundle rb= ResourceBundle.getBundle("messages",l);
        System.out.println(rb.getString("welcome"));
        System.out.println(rb.getString("login"));
        System.out.println(rb.getString("logout"));
    }
}
