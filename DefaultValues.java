public class DefaultValues
{
    byte defaultByte;
    short defaultShort;
    int defaultInt;
    long defaultLong;
    double defaultDouble;
    float defaultFloat;
    char defaultChar;
    boolean defaultBoolean;
    public static void main(String args[]){
        DefaultValues obj = new DefaultValues();
        
        System.out.println("Default Byte Value: " +obj.defaultByte);
        System.out.println("Default Short Value: " +obj.defaultShort);
        System.out.println("Default Int Value: " +obj.defaultInt);
        System.out.println("Default Long Value: " +obj.defaultLong);
        System.out.println("Default Double Value: " +obj.defaultDouble);
        System.out.println("Default Float Value: " +obj.defaultFloat);
        System.out.println("Default Char Value: " +obj.defaultChar);
        System.out.println("Default Boolean Value: " +obj.defaultBoolean);
        
        //because the default values cannot be printed with local variables
    }
}