import java.util.Scanner;
public class HealthKiosk {
    public static void main(String[] args){

      //Declaring variable letter to accept character
        char letter;
        int num=0;
        double weight,height,dosage,degree,bmi;

      System.out.println("Enter service code (P/L/T/C): ");
      Scanner input=new Scanner(System.in);
      letter=input.next().charAt(0);

      //Changing the input to uppercase.
      letter= Character.toUpperCase(letter);

      switch(letter){
          case 'P':
              System.out.println("Go to: Pharmacy Desk");
              break;
          case 'L':
              System.out.println("Go to: Lab Desk");
              break;
          case 'T':
              System.out.println("Go to: Triage Desk");
              break;
          case 'C':
              System.out.println("Go to: Counselling Desk");
              break;
          default:
              System.out.println("Invalid Service code");

      }
      String choice="";
      if(letter=='T'){
          System.out.println("Select an option below");
          System.out.println("1 for BMI");
          System.out.println("2 for Dosage round-up");
          System.out.println("3 for simple trig helper");

          Scanner trig=new Scanner(System.in);
          num=trig.nextInt();

          switch (num){
              case 1:
                  Scanner sc=new Scanner(System.in);
                  System.out.println("Please enter your weight in kg");
                  weight=sc.nextDouble();

                  Scanner tall=new Scanner(System.in);
                  System.out.println("Please enter your height in meters");
                  height=tall.nextDouble();
                  bmi= weight/Math.pow(height,2);
                  System.out.println((Math.round(bmi*10))/10.0);
                  if (bmi<18.5){
                      System.out.println("Underweight");
                  }
                  else if(bmi>=18.5 && bmi<=24.9){
                      System.out.println("Normal");
                  }
                  else if(bmi>=25.0 && bmi<=29.9){
                      System.out.println("Overweight");
                  }
                  else if(bmi>=30){
                      System.out.println("Obese");
                  }
                  break;
              case 2:
                  System.out.println("Enter the required dosage in mg");
                  Scanner myObj=new Scanner(System.in);
                  dosage=myObj.nextDouble();
                  double tablet=250.0;
                  int tablets=(int)Math.ceil(dosage/tablet);
                  System.out.println("Number of tablets is "+tablets);
                  break;
              case 3:
                  System.out.println("Enter the angle in degrees");
                  Scanner deg=new Scanner(System.in);
                  degree=deg.nextDouble();
                  double radians=Math.toRadians(degree);
                  //radians=Math.round(radians*1000)/1000.0;
                  double sinCalculation=Math.sin(radians);
                  sinCalculation=Math.round(radians*1000)/1000.0;
                  double cosCalculation=Math.cos(radians);
                  cosCalculation=Math.round(radians*1000)/1000.0;
                  System.out.println(sinCalculation);
                  System.out.println(cosCalculation);
                  break;
              default:
                  System.out.println("Invalid Input");
          }

      }
        char alphabet = (char) ('A' + (int)(Math.random() * 26));
        System.out.println("Random uppercase letter: " + alphabet);

        int num1= 3 +(int) (Math.random()*9);
        System.out.println(num1);

        int num2=3 + (int) (Math.random()*9);
        System.out.println(num2);

        int num3= 3 +(int) (Math.random()*9);
        System.out.println(num3);

        int num4=3 + (int) (Math.random()*9);
        System.out.println(num4);
        String shortID= ""+alphabet+num1+num2+num3+num4;
        System.out.println(shortID);

        if (shortID.length()==5  && Character.isLetter(shortID.charAt(0)) && Character.isDigit(shortID.charAt(1)) && Character.isDigit(shortID.charAt(2)) && Character.isDigit(shortID.charAt(3)) && Character.isDigit(shortID.charAt(4))){
         System.out.println("Valid ID");
            }
        else{
            System.out.println("Invalid ID");
        }

        Scanner user=new Scanner(System.in);
        System.out.println("Please enter your name");
        String name=user.nextLine().toUpperCase();
        char firstchar=name.charAt(0);
       //This is an alternative for the one below
        /*char above=++firstchar;
        char nextabove=++above;
        System.out.println(nextabove);*/
        char shiftedChar=(char) ('A' + (firstchar-'A' + 2) % 26);
        System.out.println(shiftedChar);
        String lastTwo= shortID.substring(shortID.length()-2);
        System.out.println(lastTwo);
        String code = "" + shiftedChar + lastTwo + "-";
        System.out.println(code);
        System.out.println("your code is " + code);

        String serviceName;
        switch (choice) {
            case "P":
                serviceName = "PHARMACY";
                break;
            case "L":
                serviceName = "LAB";
                break;
            case "T":
                serviceName = "TRIAGE";
                break;
            case "C":
                serviceName = "COUNSELING";
                break;
            default:
                serviceName = "UNKNOWN";


        }
        System.out.print("Summary: " + serviceName + "| ID=" +shortID);
        if (letter == 'T' && num == 1) {
            System.out.print("| BMI=");

        }
        System.out.println("| code=" + code);
    }
}
