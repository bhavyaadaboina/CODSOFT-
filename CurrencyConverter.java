import java.util.Scanner;
public class CurrencyConverter
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
System.out.println("Available Currencies");
System.out.println("1.INR");
System.out.println("2.USD");
System.out.println("Choose Base Currency");
int base=sc.nextInt();
System.out.println("Choose Target Currency");
int target=sc.nextInt();
System.out.println("Enter the Amount");
double amount=sc.nextDouble();
double convertedAmount=0;
{
System.out.println("Converted Amount="+amount/80);
}
if(base==2 && target==1)
{
System.out.println("Converted Amount="+amount*80);
}
System.out.println("Converted Amount ="+ convertedAmount + " " + target);
}
}