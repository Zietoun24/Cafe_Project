import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        Cafe Ca=new Cafe();
        int Option;
        do{
            System.out.println("---------------------------------");
            System.out.println("1. Add Session");
            System.out.println("2. Display All Session");
            System.out.println("3. Search By PC");
            System.out.println("4. Total in Come");
            System.out.println("5. Highest Session");
            System.out.println("6. Exit");
            System.out.println("---------------------------------");
            Option= input.nextInt();
            if(Option>0 && Option <=6){
                switch(Option){
                    case 1: Ca.addSession(); break;
                    case 2: Ca.displayAllsessions(); break;
                    case 3: Ca.searchByPc(); break;
                    case 4: Ca.totalIncome(); break;
                    case 5:Ca.highestSession(); break;
                }
            }
            else{
                System.out.println("Wrong input Try again!");
            }
        }while(Option!=6);
        System.out.println("Log out Done!");
    }
}