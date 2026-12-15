package chapter5;

public class Task5_5
{
    public static void main(String[] args)
    {
        String msg = " It is just a test";
        String enmsg = "";
        String decmsg = "";
        String key = "keybibib";

        System.out.print("Original message: ");
        System.out.println(msg);

        for(int i = 0; i < msg.length(); i++)
        {
            enmsg = enmsg + (char) (msg.charAt(i) ^ key.charAt(i % key.length()));
        }

        System.out.println("Coded message: ");
        System.out.println(enmsg);

        for(int i = 0; i < msg.length(); i++)
        {
            decmsg = decmsg + (char) (enmsg.charAt(i) ^ key.charAt(i % key.length()));
        }

        System.out.print("decoded message: ");
        System.out.println(decmsg);
    }
}
