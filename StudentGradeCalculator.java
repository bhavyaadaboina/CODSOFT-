import java.util.Scanner;
public class StudentGradeCalculator
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
int total=0;
int marks=0;
System.out.println("Enter the number of subjects");
int subjects = sc.nextInt();
for(int i=1;i<=subjects;i++)
{
System.out.println("Enter the marks of the subjects");
marks=sc.nextInt();
 total+=marks;
}
double average = (double) total/subjects;
String grade;
if(average>90)
{
System.out.println(grade="A+");
}
else if(average>80)
{
    System.out.println(grade="A");
}
else if(average>70)
{
    System.out.println(grade="B");
}
else if(average>60)
{
    System.out.println(grade="C");
}
else if(average>80)
{
    System.out.println(grade="D");
}
else 
{
    System.out.println(grade="F");
}
System.out.println("\n RESULT");
System.out.println(" Total marks="+total);
System.out.println("Average Percentage="+average);
System.out.println("Grade="+grade);
sc.close();
}
}




