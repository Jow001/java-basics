package chapter3;

public class Task3_1
{
    public static void main(String args[])
            throws java.io.IOException
    {
            char choice;
            System.out.println("Reference:");
            System.out.println("   1. if");
            System.out.println("   2. switch");
            System.out.println("Choose:");
            choice = (char) System.in.read();

            System.out.println("\n");

            switch(choice)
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
                default:
                    System.out.print("Request is not found");
            }
    }
}
