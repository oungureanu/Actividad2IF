package Actividad2;
import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc;
		sc = new Scanner(System.in);


		
		int num,num2;
		
		System.out.print("Me puedes decir un numero?");
		num=sc.nextInt();
		
		System.out.print("Me puedes decir un numero?");
		num2=sc.nextInt();
		
		if (num<num2) {
			System.out.println(num2 +" es mayor que " +num);
			
		if (num>num2)
		System.out.print(num +" es mayor que " +num2);
		
		}
		
		else {
			System.out.print(num2 + " y "  + + num +" son iguales " );

		}
		
		sc.close();

		}
	}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		


