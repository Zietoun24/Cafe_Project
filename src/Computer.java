public class Computer {
    private int hoursUsed; private double pricePreHour=0.5; private String pcNumber; private double Calculate;
    Computer(String pcNumber, int hoursUsed ){
        this.hoursUsed=hoursUsed;
        this.pcNumber=pcNumber;
    }
    public String getPcNumber(){
        return pcNumber;
    }
    public double Calculate(){
        return Calculate=hoursUsed*pricePreHour;
    }
    public void display(){
        System.out.println("PC Number: "+pcNumber+"\tHours Used: "+hoursUsed+"\tPrice pre-Hour: "+pricePreHour+"\nTotal = "+Calculate);
    }
}
