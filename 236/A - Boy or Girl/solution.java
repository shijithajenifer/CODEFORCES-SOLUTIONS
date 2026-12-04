import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		String str=scan.nextLine();
		char[] ch=str.toCharArray();
        Set<Character> set1=new HashSet<>();
        for(char c:ch){
            set1.add(c);
        }
		if(set1.size()%2==0){
		    System.out.print("CHAT WITH HER!");
		}
		else{
		    System.out.print("IGNORE HIM!");
		}
	}
}