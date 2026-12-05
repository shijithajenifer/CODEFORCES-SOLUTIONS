import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String str=scan.nextLine();
        String res=Character.toUpperCase(str.charAt(0)) + str.substring(1);
        System.out.println(res);
    }
}