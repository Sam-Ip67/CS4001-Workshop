
/**
 * Write a description of class DataTypeInspector here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeInspector
{
   public static void main (String args[]){
       byte b = 127;
       short s= 145;
       int i= 90;
       long l = 100L;
       double d = 1234;
       float f = 2130f;
       char c = 'H';
       boolean bb = true;
       
       System.out.println("byte:" +b);
       System.out.println("short:" +s);
       System.out.println("int:" +i);
       System.out.println("long:" +l);
       System.out.println("double:" +d);
       System.out.println("float:" +f);
       System.out.println("char:" +c);
       System.out.println("boolean:" +bb);
   }
}