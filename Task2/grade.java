import java.util.Scanner;

public class grade{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of subjects:");
        int sub = sc.nextInt();
        int total = 0;
        for(int i=1;i<=sub;i++){
            System.out.println("Enter marks for subject "+i);
            int m = sc.nextInt();
            while (m<0||m>100) {
                System.out.println("Invalid marks! Enter between 0 to 100");
                m=sc.nextInt();
            }
            total +=m;
        }
        double a = (double)total/sub;
        String g;
        if(a>=75){
            g="Distinction";
        }
        else if(a<75 && a>=60){
            g="First Class";
        }
        else if(a<60 && a>=45){
            g="Second Class";
        }
        else if(a<45 && a>=40){
            g="Pass";
        }
        else{
            g="Fail";
        }

        System.out.println("\n-------Result---------");
        System.out.println("Total Marks:"+total);
        System.out.println("Average Percentage:"+a+"%");
        System.out.println("Grade:"+g);
        sc.close();
    }
}