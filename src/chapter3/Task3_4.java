package chapter3;

public class Task3_4
{
    public static void main(String[] args)
            throws java.io.IOException
    {
        char symbol = (char) System.in.read();

        int symbols = 0, spaces = 0;

        while(symbol != '.')
        {
            if(symbol != ' ')
            {
                symbols++;
            }
            else
            {
                spaces++;
            }
            symbol = (char) System.in.read();
        }

        System.out.println("Symbols: " + symbols);
        System.out.println("Spaces: " + spaces);
    }
}

