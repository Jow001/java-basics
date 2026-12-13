package chapter3;

public class Task3_7
{
    public static void main(String[] args)
            throws java.io.IOException
    {
        char symbol;
        int changed = 0;

        while((symbol = (char) System.in.read()) != '.')
        {
            if(symbol >= 65 && symbol <= 90)
            {
                symbol = (char)(symbol + 32);
                changed++;
            }
            else if(symbol >= 97 && symbol <= 122)
            {
                symbol = (char)(symbol - 32);
                changed++;
            }
            System.out.print(symbol);
        }
        System.out.print(changed);
    }
}
