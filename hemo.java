import java.util.*;

public class hemo {
   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      byte status=0;
      System.out.print("Enter your Hemoglobin level: ");
      float level = scan.nextFloat();
      System.out.println(
            "Option : \n 1. Birth \n 2. <1 month \n 3. 1-2 month \n 4. 2-6 month \n 5. 6 month - 1year \n 6. 2year- 6 year \n 7. 6 year -12 year \n 8. 12 year - 18 year \n 9.above 18 years");
      System.out.print("Enter your Age Category :");
      int option = scan.nextInt();
      if (option == 1) {
         if (level >= 13.5 && level <= 24) {
            status=0;
            System.out.println("Hemoglobin level is correct");
         } else if (level < 13.5) {
            status=-1;
            System.out.println("Hemoglobin level is Low");
         } else if (level > 24) {
            status=1;
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 2) {
         if (level >= 10.0 && level <= 20.0) {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 10.0) {
            System.out.println("Hemoglobin level is Low");
         } else if (level > 20.0) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 3) {
         if (level >= 10.0 && level <= 18) {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 10.0) {
            System.out.println("Hemoglobin level is Low");
         } else if (level > 18) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 4) {
         if (level >= 9.5 && level <= 14) {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 9.5) {
            System.out.println("Hemoglobin level is Low");
         } else if (level > 14) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 5) {
         if (level >= 10.5 && level <= 13.5) {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 10.5) {
            System.out.println("Hemoglobin level is Low");
         } else if (level > 13.5) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      String suggestion = ("To boost hemoglobin levels, prioritize iron-rich foods like lean meats, leafy greens, and legumes paired with vitamin C sources like citrus to maximize absorption. You should also ensure adequate intake of folate and vitamin B12 from eggs or fortified cereals while avoiding tea or coffee during meals, as they can block iron uptake.");
      if (option == 6) {
         if (level >= 11.5 && level <= 13.5) {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 11.5) {
            System.out.println("Hemoglobin level is Low" + "\nSuggestion : " + suggestion);
         } else if (level > 13.5) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 7) {
         if (level >= 11.5 && level <= 15.5) {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 11.5) {
            System.out.println("Hemoglobin level is Low" + "\nSuggestion : " + suggestion);
         } else if (level > 15) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 8) {
         System.out.print("Enter the Gender F or M : ");
         String gender = scan.next();

         if (level >= 13 && level <= 16 && gender == "M") {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 13) {
            System.out.println("Hemoglobin level is Low " + "\nSuggestion : " + suggestion);
         } else if (level > 16) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      } else if (option == 8) {
         System.out.print("Enter the Gender F or M : ");
         String gender = scan.next();
         if (level >= 12 && level <= 16 && gender == "F") {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 12) {
            System.out.println("Hemoglobin level is Low" + "\nSuggestion : " + suggestion);
         } else if (level > 16) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      if (option == 9) {
         System.out.print("Enter the Gender F or M : ");
         String gender = scan.next();
         if (level >= 13.6 && level <= 17.7 && gender == "M") {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 13.6) {
            System.out.println("Hemoglobin level is Low" + "\nSuggestion : " + suggestion);
         } else if (level > 17.7) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      } else if (option == 9) {
         System.out.print("Enter the Gender F or M : ");
         String gender = scan.next();
         if (level >= 13 && level <= 16 && gender == "F") {
            System.out.println("Hemoglobin level is correct");
         } else if (level < 13) {
            System.out.println("Hemoglobin level is Low" + "\nSuggestion : " + suggestion);
         } else if (level > 16) {
            System.out.println("Hemoglobin level is High");
         } else {
         }
      }
      scan.close();
      if (status==0){
         System.out.println("");
      }
      else if(status==-1){

      }
      else if(status==-1){

      }
      else{
         System.out.println("something wrong with the code. Contact developer");
      }
   }
}
