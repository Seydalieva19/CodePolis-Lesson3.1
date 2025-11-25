import java.util.Scanner;

public class Main{
    public static void main(String[] arg) {

        Scanner imput = new Scanner(System.in);

        System.out.print("Zəhmət olmasa olduğunuz şəhəri daxil edin:");
        String seher = imput.next();
        System.out.print("Sifarişinizin məbləğini daxil edin:");
        double mebleq = imput.nextDouble();

        switch(seher){
            case "Bakı":
                if(mebleq >= 50){
                    System.out.println("50 manat və üzrəi şifatişlərdə çatdırılma pulsuzdur");
                }else{
                    System.out.println("Çatdırılma 5 azn.");
                }
                break;
            case"Sumqayıt":
                if(mebleq >= 50){
                    System.out.println("50 manat və üzrəi şifatişlərdə çatdırılma pulsuzdur");
                }else{
                    System.out.println("Çatdırılma 7 azn.");
                }
                break;
            case"Xırdalan":
                if(mebleq >= 50){
                    System.out.println("50 manat və üzrəi şifatişlərdə çatdırılma pulsuzdur");
                }else{
                    System.out.println("Çatdırılma 6 azn.");
                }
                break;
            default:
                System.out.println("Xidmət mövcud deyil!");

        }


        }


    }


