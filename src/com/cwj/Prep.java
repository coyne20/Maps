package com.cwj;

import java.util.Formatter;

public class Prep {
    /*
    public static void main(String[] args)
    {
        char character = '}';
        Formatter formatSpecifier = new Formatter();
        formatSpecifier.format("%d", (int)character);
        System.out.println("The ASCII value of the character "+ character + " is " + formatSpecifier);
    }
    */

    /*
    public static void main(String[] args) {

        char ch = 'a';
        int ascii = ch;
        // You can also cast char to int
        int castAscii = (int) ch;

        System.out.println("The ASCII value of " + ch + " is: " + ascii);
        System.out.println("The ASCII value of " + ch + " is: " + castAscii);
    }
     */
    /*
    public static void main(String[] args)
    {
        char ch = '}';
        int ascii = ch;
        System.out.println("The ASCII value of " + ch + " is: " + ascii);
    }
     */
    /*
    public static void main(String[] args)
    {
        try {
            String sp = "}";
            byte[] bytes = sp.getBytes("US-ASCII");
            System.out.println("The ASCII value of "+ sp.charAt(0) + " is "+ bytes[0]);
        }
        catch (UnsupportedEncodingException e) {
            System.out.println("OOPs!!!UnsupportedEncodingException occurs.");
        }
    }
     */
    public static void main(String[] args)
    {
        char ch = '}';
        System.out.println("The ASCII value of " + ch + " is: " + (int)ch);
    }
}