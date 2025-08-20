/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab_borlado_sebastienandrei;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class IfStatementLab_Borlado_SebastienAndrei {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner scanner=new Scanner(System.in);  // TODO code application logic here
     System.out.println("Please enter your age");
       int age=scanner.nextInt();
       
       if(age<13){
           System.out.println("You are a child");
       }
       else if(age >=13 && age <=19){
           System.out.println("You are a teenager");
       }
       else{System.out.println("You are an adult");}
    
System.out.println("what is todays temperature in Celsius ?");
        
        double temp=scanner.nextDouble();
        
        
        if (temp<0){
            System.out.println("Freezing point" );
        }
        else if (temp>=0 & temp<=25){
            System.out.println("Normal weather");
        }       
        else {System.out.println("Hot weather");
    }        
    
System.out.println("Enter your test score bro");
       
      int score=scanner.nextInt();
      
      if(score>=90){
          System.out.println("Excellent bro");
      }
      else if(score>=75 & score<=89){
          System.out.println("Good bro");
      }
      else{
          System.out.println("Needs Improvement bro");}

System.out.println("Enter the radius of a circle");
      double r=scanner.nextDouble();
       
      double area=(Math.PI*Math.pow(r, 2));
      double circumference=(2*Math.PI*r);
      
      System.out.println("The area = "+area);
      System.out.println("The circumference = " +circumference);

      
      
      System.out.println("Enter an integer");
       int num=scanner.nextInt();
       
       if (num%2==0){
           System.out.println(num +" is even"); 
       }
       else{System.out.println(num + " is odd");// TODO code application logic here
    }
      
      
      
      
      
      
      
      
      
}
    }

