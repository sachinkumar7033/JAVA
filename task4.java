import java.util.Scanner;
public class task4{
public static void main(String[]args){

Scanner s=new Scanner(System.in);

System.out.print("ENTER YOUR NAME : ");
String name=s.nextLine();

System.out.print("ENTER YOUR AGE : ");
int age=s.nextInt();

System.out.print("WELCOME "+name+" your age is : "+age);

}
}