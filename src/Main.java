
import java.util.Scanner;
public class Main {
    static boolean isValidId(String id){
        if(id.length() >6){
            return false;
        }
        int sum=0;
        char c;
        for(int i=0;i<id.length()-1;i++){
            c = id.charAt(i);
            sum+=c-'0';
        }
        //System.out.println(sum%10);
        if (sum==id.charAt(id.length()-1)-'0'){
            return true;
        }
        return false;
    }


    static int findIndex(String[][] clients, int count, String id){


        return 0;
    }

    static int addClient(String[][] clients,double[][] acc,double[][] history,double[][] loan,
                         double[][] monthly,double[] dailyOut,boolean[]  locked, double[][] fx,int count, String id, String name,
                         String phone, String pin){

        if(count == 0){
            clients[count][0] = id;
            clients[count][1] = name;
            clients[count][2] = phone;
            clients[count][3] = pin;

            acc[count][0] = 0;
            acc[count][1] = 0;
            System.out.println(clients[0][1]);

            return 1;
        }
        if (count >= 1) {
            while (clients[count][0].compareTo(id) > 0) {
                clients[count+1] = clients[count-1];
                clients[count][0] = id;
                count--;
            }
        }
        clients[count][0] = id;
        clients[count][1] = name;
        clients[count][2] = phone;
        clients[count][3] = pin;

        acc[count][0] = 0;
        acc[count][1] = 0;
        System.out.println(clients[0][1]);

        return 1;
    }
    //    ==========================MAIN========================
    public static void main(String[] args) {
        final int MAX = 50;
        int count = 0, month = 0;
        String[][] clients  = new String[MAX][4];  // {id, name, phone, pin}
        double[][] acc      = new double[MAX][2];  // [0] current, [1] savings
        double[][] history  = new double[MAX][];   // jagged: +in / -out
        double[][] loan     = new double[MAX][];   // jagged: installments left
        double[][] monthly  = new double[MAX][12]; // total at each month end
        double[]   dailyOut = new double[MAX];     // taken out today
        boolean[]  locked   = new boolean[MAX];    // 3 wrong PINs
        // Module 6 (teams of 6):
        double[][] fx       = new double[MAX][3];  // USD, EUR, SAR held
        double[][] rates    = {{48.50, 49.10}, {52.20, 52.90}, {12.90, 13.10}};
        Scanner scan= new Scanner(System.in);
        int choice;

        do {
            System.out.println("================ Mini Bank ================\n" +
                    " 1. Add client     2. Delete client   3. Deposit\n" +
                    " 4. Withdraw       5. Transfer        6. Move to savings\n" +
                    " 7. Statement      8. Request loan    9. Pay installment\n" +
                    "10. New day       11. Month end      12. Reports\n" +
                    "13. Currency      0. Exit\n" +
                    "Choice: ");
            choice = scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1:
                    String id,name,phone,pin;
                    do {
                        System.out.println("please enter your ID \n ID should be 6 characters, all digits, and the last digit equals the sum of the \n first five % 10.: ");
                        id = scan.nextLine();
                        System.out.println(id);
                    } while(!isValidId(id));
                    System.out.println("please enter your Name: ");
                    name = scan.nextLine();
                    System.out.println("please enter your Phone number: ");
                    phone = scan.nextLine();
                    System.out.println("please enter your PIN: ");
                    pin = scan.nextLine();
                    count+= addClient(clients,acc,history,loan,monthly,dailyOut,locked,fx,count,id,name,phone,pin);
                    System.out.println(findIndex(clients,4,"303039"));
                    System.out.println("count: "+count);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                case 13:
                    break;
            }

        }while (choice !=0);

    }

}

