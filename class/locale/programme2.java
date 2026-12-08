import java.util.*;
public class programme2{

    public static void main(String args[]){
        System.out.println("Eneter your choice 1-> hindi, 2-> english, 3->french");
        Scanner sc= new Scanner(System.in);
        Locale l;
        int x= sc.nextInt();
        if(x==1){
            l= new Locale("hi");
        }
        else if(x==2){
            l= new Locale("en");
        }else{
            l= new Locale("fr");
        }
        ResourceBundle rb= ResourceBundle.getBundle("messages",l);
        System.out.println(rb.getString("welcome"));
        System.out.println(rb.getString("login"));
        System.out.println(rb.getString("logout"));
    }
}