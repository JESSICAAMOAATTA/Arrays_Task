
import java.util.Scanner;
import java.util.Random;
public class HealthKiosk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Ashesi Health Kiosk!");
        System.out.println("Enter service code (P/L/T/C): ");
        int triageChoice = 0;
        char letter = sc.next().charAt(0);
        letter = Character.toUpperCase(letter);

        //TASK 1 : SERVICE ROUTER
        switch (letter) {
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
                System.out.println("Go to: Counseling Desk");
                break;
            default:
                System.out.println("Invalid service code");
                sc.close();
                return;
        }

        //Metrics in triage -TASK 2
        double metric = 0;
        double bmiRound = 0;
        if (letter == 'T') {
            System.out.println("Choose 1 for BMI, 2 for Dosage and 3 for simple trig helper");
            int number = sc.nextInt();
            triageChoice = number;

            if (number == 1) {
                System.out.println("Enter weight(kg): ");
                double weight = sc.nextDouble();
                System.out.println("Enter height(m): ");
                double height = sc.nextDouble();
                double bmi = weight / Math.pow(height, 2);
                bmiRound = Math.round(bmi * 10) / 10.0;
                metric = Math.round(bmi);

                System.out.print("BMI : " + bmiRound + " Category: ");
                if (bmiRound < 18.5) {
                    System.out.println("Underweight");
                } else if (bmiRound >= 18.5 && bmiRound <= 24.9) {
                    System.out.println("Normal");
                } else if (bmiRound > 24.9 && bmiRound <= 29.9) {
                    System.out.println("Overweight");
                } else {
                    System.out.println("Obese");
                }


            } else if (number == 2) {
                System.out.print("Enter the dosage needed(mg) : ");
                double dosage = sc.nextDouble();
                int tablets = (int) Math.ceil(dosage / 250.0);
                metric = tablets;
                System.out.println("Tablets: " + tablets);
            } else if (number == 3) {
                System.out.print("Enter angle in degrees: ");
                double degreesAngle = sc.nextDouble();
                double radianAngle = Math.toRadians(degreesAngle);
                double sine = Math.round(Math.sin(radianAngle) * 1000) / 1000.0;
                double cosine = Math.round(Math.cos(radianAngle) * 1000) / 1000.0;
                System.out.println("sin = " + sine + ", cos = " + cosine);
                metric = (int) Math.round(Math.sin(radianAngle) * 100);
                        }

        }

        //ID generation through randomness -TASK 3
        Random random = new Random();
        char randomLetter = (char) ('A' + random.nextInt(26));
        int rand1 = 3 +random.nextInt(7);
        int rand2 = 3 +random.nextInt(7);
        int rand3 = 3 +random.nextInt(7);
        int rand4 = 3 +random.nextInt(7);
        String theID = "" +  randomLetter + rand1+ rand2+rand3+rand4;
        System.out.println("ID: " + theID);


//Validating the ID
        if (theID.length() != 5) {
            System.out.println("Invalid length");
        }else if (!Character.isLetter(theID.charAt(0))) {
            System.out.println("Invalid: The first char must be a letter");
        } else {
           if (! (Character.isDigit(theID.charAt(1)) &&
                   Character.isDigit(theID.charAt(2)) &&
                   Character.isDigit(theID.charAt(3)) &&
                   Character.isDigit(theID.charAt(4)))) {
               System.out.println("Invalid: last 4 must be digits");
           }else {
               System.out.println("ID OK");
           }

        }

//TASK 4: DISPLAY CODE


        System.out.print("Enter your first name :");
        String firstName = sc.next();
        char base = Character.toUpperCase(firstName.charAt(0));

        char shifted = (char)('A' + (base - 'A' + 2) % 26);

        String lastTwo = theID.substring(theID.length() - 2);

        String finalCode;
        if (letter == 'T') {
            finalCode = "" + shifted +lastTwo+ "-" + (int) metric;
        } else {
            finalCode = "" + shifted +lastTwo;

        }

        System.out.println("Display Code: " + finalCode);


        //TASK 5 -SUMMARY
        String finalSummary;
        switch (letter) {
            case 'P':
                finalSummary = "PHARMACY | ID=" +theID + " | Code=" + finalCode;
                break;
            case 'T':
                if (triageChoice ==1) {
                    finalSummary = "TRIAGE | ID=" + theID + " | BMI=" + bmiRound + " | Code=" + finalCode;
                } else {
                    finalSummary = "TRIAGE | ID=" +theID + " | Code=" + finalCode;
                }
                break;
            case 'L':
                finalSummary = "LAB | ID=" +theID + " | Code=" + finalCode;
                break;
            case 'C':
                finalSummary = "COUNSELING | ID=" +theID + " | Code=" + finalCode;
                break;
            default:
                finalSummary = "Invalid Service";
        }
        System.out.println("Summary: " + finalSummary);
        sc.close();


    }
}