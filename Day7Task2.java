import java.util.Scanner;
public class Day7Task2{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int position = str.lastIndexOf(" ");
        String result = str.substring(0, position);
        System.out.println(result);
    }
}