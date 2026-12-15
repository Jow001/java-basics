package chapter5;

public class Task5_4
{
    public static void main(String[] args)
    {
        double array[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        double average = 0;

        for(double x : array)
        {
            average = average + x;
        }

        average = average / 10;

        System.out.println("Arithmetic mean: " + average);
    }

}
