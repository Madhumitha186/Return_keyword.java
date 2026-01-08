public class Returnkeyword{

    int getsoap(int money)
    { 
       int soap_price = 18;
       int rem = 20 - 18;
       return rem;
    }
    public static void main(String args[])
    {
        Returnkeyword obj1 = new Returnkeyword();
        int remainder=obj1.getsoap(20);
        System.out.println(remainder);
    }
}