package chapter4;

class Vehicle
{
    int passengers;
    int fuelcap;
    int mpg;

    Vehicle(int p, int f, int m)
    {
        passengers = p;
        fuelcap = f;
        mpg = m;
    }

    int range()
    {
     return fuelcap * mpg;
    }

    double fuelneeded(int miles)
    {
        return (double) miles / mpg;
    }
}

public class Task4_1
{
    public static void main(String args[])
    {
        Vehicle minivan = new Vehicle(7, 16, 21);
        Vehicle sportcar = new Vehicle(2, 14, 12);
        int dist = 252;

        System.out.println("To ride " + dist + " miles, minivan need " + minivan.fuelneeded(dist) + " gallons");
        System.out.println("To ride " + dist + " miles, sportcar need " + sportcar.fuelneeded(dist) + " gallons");
    }
}
