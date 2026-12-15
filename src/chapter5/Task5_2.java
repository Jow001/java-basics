package chapter5;

class CharQueue
{
    char q[];
    int putloc, getloc;

    CharQueue(int size)
    {
        q = new char[size];
        putloc = getloc = 0;
    }

    void put(char ch)
    {
        if(putloc == q.length)
        {
            System.out.println(" - Queue is full");
            return;
        }

        q[putloc++] = ch;
    }

    char get()
    {
        if(getloc == putloc)
        {
            System.out.println(" - Queue is empty");
            return (char) 0;
        }

        return q[getloc++];
    }
}

class IntQueue
{
    int q[];
    int putloc, getloc;

    IntQueue(int size)
    {
        q = new int[size];
        putloc = getloc = 0;
    }

    void put(int i)
    {
        if(putloc == q.length)
        {
            System.out.println(" - Queue is full");
            return;
        }

        q[putloc++] = i;
    }

    boolean isEmpty()
    {
        if(getloc == putloc)
        {

            return true;
        }

        return false;
    }

    int get()
    {
        if(isEmpty())
        {
            System.out.println(" - Queue is empty");
            return 0;
        }
        return q[getloc++];
    }
}

class DoubleQueue
{
    double q[];
    int putloc, getloc;

    DoubleQueue(int size)
    {
        q = new double[size];
        putloc = getloc = 0;
    }

    boolean isEmpty()
    {
        if(getloc == putloc)
        {
            return true;
        }

        return false;
    }

    void put(double k)
    {
        if(putloc == q.length)
        {
            System.out.println(" - Queue is full");
            return;
        }

        q[putloc++] = k;
    }

    double get()
    {
        if(isEmpty())
        {
            System.out.println(" - Queue is empty");
            return 0;
        }
        return q[getloc++];
    }
}

public class Task5_2
{
    public static void main(String args[])
    {
        CharQueue bigcharQ = new CharQueue(100);
        CharQueue smallcharQ = new CharQueue(4);
        char ch;
        int i;

        System.out.println("Using queue bigQ for saving alphabet");
        for(i = 0; i < 26; i++)
        {
            bigcharQ.put((char) ('A' + i));
        }

        System.out.print("Content queue bigQ: ");
        for(i = 0; i < 26; i++)
        {
            ch = bigcharQ.get();
            if(ch != (char) 0)
            {
                System.out.print(ch);
            }
        }

        System.out.print("\n");

        System.out.println("Using of queue smallQ for error generation");
        for(i = 0; i < 5; i++)
        {
            System.out.print("Saving try " + (char) ('Z' - i));

            smallcharQ.put((char) ('Z' - i));

            System.out.println();
        }
        System.out.println();

        System.out.println("Content of smallQ queue: ");
        for(i = 0; i < 5; i++)
        {
            ch = smallcharQ.get();

            if(ch != (char) 0)
            {
                System.out.print(ch);
            }
        }

        System.out.println();
        System.out.println();

        IntQueue bigintQ = new IntQueue(100);
        IntQueue smallintQ = new IntQueue(4);

        System.out.println("Using queue bigQ for saving numbers");
        for(i = 0; i < 26; i++)
        {
            bigintQ.put(i);
        }

        System.out.print("Content queue bigQ: ");
        for(i = 0; i < 26; i++)
        {
            if(!bigintQ.isEmpty())
            {
                System.out.print(bigintQ.get() + " ");
            }
        }

        System.out.print("\n");

        System.out.println("Using of queue smallQ for error generation");
        for(i = 0; i < 5; i++)
        {
            System.out.print("Saving try " + i);

            smallintQ.put(i);

            System.out.println();
        }
        System.out.println();

        System.out.println("Content of smallQ queue: ");
        for(i = 0; i < 5; i++)
        {
            if(!smallintQ.isEmpty())
            {
                System.out.print(smallintQ.get() + " ");
            }
        }
    }
}
