package chapter4;
class Help
{
    void helpon(int what)
    {
        switch(what)
        {
            case '1':
                System.out.println("Instruction if:\n");
                System.out.println("if(condition) insturction;");
                System.out.println("else instruction;");
                break;
            case '2':
                System.out.println("Instruction switch: \n");
                System.out.println("switch(expression){");
                System.out.println("  case const:");
                System.out.println("    subsequence of instructions");
                System.out.println("    break;");
                System.out.println("   // ...");
                System.out.println("}");
                break;
            case '3':
                System.out.println("Cycle for:\n");
                System.out.print("for(initialization; condition; iteration)");
                System.out.println("  instruction;");
                break;
            case '4':
                System.out.println("Cycle while:\n");
                System.out.println( "while(condition) instruction;");
                break;
            case '5':
                System.out.println("Cycle do-while:\n");
                System.out.println("do {");
                System.out.println("  instruction;");
                System.out.println("} while(condition);" );
                break;
            case '6':
                System.out.println("Instruction break:\n");
                System.out.println("break; or break mark");
                break;
            case '7':
                System.out.println("Instruction continue:\n");
                System.out.println("continue; or continue mark");
                break;
        }
        System.out.println();
    }

    void showmenu()
    {
        System.out.println("Reference:");
        System.out.println("   1. if");
        System.out.println("   2. switch");
        System.out.println("   3. for");
        System.out.println("   4. while");
        System.out.println("   5. do-while");
        System.out.println("   6. break");
        System.out.println("   7. continue");
        System.out.println("Choose: (q - exit)");
    }

    boolean isvalid(int ch)
    {
        if(ch < '1' | ch > '7' & ch != 'q')
        {
            return false;
        }
        else
        {
            return true;
        }
    }
}

public class Task4_2
{
    public static void main(String args[])
            throws java.io.IOException
    {
        Help hlpobj = new Help();

        char choice, ignore;

        for(;;)
        {
            do
            {
             hlpobj.showmenu();

             choice = (char) System.in.read();

             do
             {
                 ignore = (char) System.in.read();

             }
             while(ignore != '\n');
            }
            while(!hlpobj.isvalid(choice));

            if(choice == 'q')
            {
                break;
            }

            System.out.println("\n");

            hlpobj.helpon(choice);
        }
    }
}
