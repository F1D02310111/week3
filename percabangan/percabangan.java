import java.util.Scanner;

public class percabangan{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nilai (0-100): ");
        int nilai= scanner.nextInt();
 
        if (nilai >= 60){
            System.out.println("Status: Lulus");
        }else{
            System.out.println("Status: Tidak Lulus");
        }

        char grade;
        if (nilai >= 85){
            grade = 'A';
        }else if (nilai >=70){
            grade = 'B';
        }else if (nilai >=60){
            grade = 'C';
        }else if (nilai >=50){
            grade = 'D';
        }else {
            grade = 'E';
        }
        System.out.println("Grade: " + grade);
    }
}