import java.util.*;
public class StudentGradeCalculator
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of subjects");
        int n = sc.nextInt();
        int marks[] = new int[n];
        int total = 0;

        for(int i = 0; i < n; i++)
        {
           System.out.println("Enter marks obtained in subject "+ (i+1) + " (out of 100):");
           marks[i] = sc.nextInt();
           total += marks[i];
        }

        double average = (double)total / n;
        char grade;
        if(average >= 90)
        {
            grade = 'A';
        }
        else if(average >= 75)
        {
            grade = 'B';
        }
        else if(average >= 60)
        {
            grade = 'C';
        }
        else{
            grade = 'F';
        }
        System.out.println("Result");
        System.out.println("Total Marks = " + total + " / " + (n * 100));
        System.out.println("Average Percentage = " + average + "%");
        System.out.println("Grade = " + grade);

        sc.close();
    }
}
