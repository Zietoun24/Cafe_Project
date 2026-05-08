import java.util.Scanner;
public class Cafe {
    Scanner input=new Scanner(System.in);
    Computer[] C=new Computer[40];
    int count=0;
    public void addSession(){
        if(count == 40){
            System.out.println("Storage Full");
        }
        else{
            System.out.println("Enter Pc Number: ");
            String Num= input.next();
            System.out.println("Enter Hour Rent: ");
            int hour= input.nextInt();
            C[count]=new Computer(Num,hour);
            count++;
        }
    }
    public void displayAllsessions(){
        for(int i=0; i<count; i++){
            System.out.print(1+i+". ");
            C[i].display();
        }
    }
    public void searchByPc(){
        System.out.print("Enter Pc Number: ");
        String Pc= input.next();
        boolean found=false;
        for(int i=0; i<count; i++){
            if(C[i].getPcNumber().equalsIgnoreCase(Pc)){
                System.out.println("Subject Founded !");
                C[i].display();
                found=true;
            }
            if(!found){
                System.out.println("Subject Not Founded!");
            }
        }
    }
    public void totalIncome(){
        System.out.print("Enter Pc Number: ");
        String Pc= input.next();
        for(int i=0; i<count; i++){
            if(C[i].getPcNumber().equalsIgnoreCase(Pc)){
                C[i].Calculate();
                System.out.println("done!");
            }
            else{
                System.out.println("Subject Not Founded!");
            }
        }

    }
    public void highestSession(){
        double Max=C[0].Calculate();
        for(int i=0; i<count; i++){
            if(C[i].Calculate()>Max){
                Max=C[i].Calculate();
            }
        }
        System.out.println("The Highest Session: "+Max);
    }
}
