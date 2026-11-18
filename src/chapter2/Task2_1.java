package chapter2;

public class Task2_1
{
    public static void main(String args[])
    {
        double distance;
        double echoTime = 1;
        double soundSpeed = 340;
        double feetInmeter = 3.28;

        distance = (340 * (echoTime / 2)) * feetInmeter ;
 
        System.out.println("Distance to object is " + distance + " foots");
    }
}
