import java.util.Scanner;
public class main{
    public static void main(String[]args){

        Scanner input=new Scanner(System.in);

        System.out.print("Enter your name : ");
        String name =input.nextLine();
        
        System.out.print("Enter your age : ");
        int age=input.nextInt();

        input.nextLine(); 

        System.out.print("Enter your addres : ");
        String addres=input.nextLine();



        System.out.print("your name is : "+name+ "\nyour agee is : "+age+ "\nyour addres is : "+addres);
    }
}
