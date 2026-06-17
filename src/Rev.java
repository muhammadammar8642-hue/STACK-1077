import java.util.Scanner;
import java.util.Stack;

public class Rev {
    public static void main(String[] args) {
        Scanner scc=new Scanner(System.in);


        System.out.println("Enter The String");
        String string = scc.nextLine();

        System.out.println("Before Reversing: "+string);
        Stack<Character> in=new Stack<>();

        for (char ch:string.toCharArray()){
            in.push(ch);
        }

        String fore="";
        while (!in.isEmpty()){
            fore+=in.pop();
        }
        System.out.println("Reversed String: "+fore);



    }
}
