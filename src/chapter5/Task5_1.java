package chapter5;

public class Task5_1
{
    public static void main(String[] args)
    {
        String nums[] = {"Hello", "pp", "bigger", "adasdasdsdw", "code", "plk", "ggrdf", "butterfly", "icntbrth", "fgfged"};

        int a, b;
        String t = new String();
        int size = 10;

        System.out.print("Original array: ");
        for(int i = 0; i < size; i++)
        {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

        for(a = 1; a < size; a++)
        {
            for(b = size - 1; b >= a; b--)
            {
                if((nums[b - 1].compareToIgnoreCase(nums[b])) > 0)
                {
                    t = nums[b - 1];
                    nums[b - 1] = nums[b];
                    nums[b] = t;
                }
            }
        }
        System.out.print("Sorted array: ");
        for(int i = 0; i < size; i++)
        {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}