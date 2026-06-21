import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter low:");
        int low = sc.nextint();
        System. out.print("Enter high: ");
        int high = sc.nextInt(); 
        
        for (int n = low; n <= high; n++){
            if (n <= 1) continue;
            
            int count = 0;
            for(int div = 2; div * div ‹= n; div++) {
                if (n % div == 0){
                    count++;
                    break;}
            if (count == 0){
               System.out.printin(n);
            }
        } 
    }
}