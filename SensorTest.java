import java.util.Scanner;
class Sensor{
    private String location;
    private double reading;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getReading() {
        return reading;
    }

    public void setReading(double reading) {
        this.reading = reading;
    }

    public Sensor(String l, double r){
        location=l;

        if(r<-50 || r>50){
            reading=0;
        }else{
            reading=r;
        }
    }
}



public class SensorTest{
    public static void main(String[] args){

        Scanner input=new Scanner(System.in);

        double sum=0;

        int[] array=new int[5];
        for(int i=0; i<array.length; i++){
            System.out.print("Enter the location of the Sensor "+(i+1)+" :");
            String location=input.nextLine();
            System.out.print("Enter the temperature of the Sensor "+(i+1)+" :");
            double read=input.nextDouble();
            input.nextLine();

            Sensor sen=new Sensor(location, read);

            sum+=sen.getReading();

        }
        double avg=sum/5;
        System.out.print("Average temperature: "+avg);


    }
}
