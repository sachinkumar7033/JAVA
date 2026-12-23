import java.util.Scanner;

public class task3{

public static void main(String[] args){
 
Scanner input=new Scanner(System.in);

System.out.print("---RIGHT HALF PYRAMID-----\n");

int i=1;

while(i<=5){

int j=1;

while(j<=i){
System.out.print(" * ");
j++;
}

System.out.print("\n");
i++;

}
}
}
