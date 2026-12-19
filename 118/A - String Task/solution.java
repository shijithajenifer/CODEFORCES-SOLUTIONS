import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String str=scan.nextLine().toLowerCase();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch!='a' && ch!='e' && ch!='y' && ch!='i' &&  ch!='o' && ch!='u'){
                sb.append('.');
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}