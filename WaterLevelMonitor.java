
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String args[])
    {
        int waterlevel=1000;
        System.out.print("Water level is"+waterlevel);
        if (waterlevel>=100){
            System.out.println("Warning!! The water level is High");
        }
        else{
            System.out.print("The water level is Normal");
        }
    }
}