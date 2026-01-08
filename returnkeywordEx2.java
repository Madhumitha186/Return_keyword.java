public class ReturnkeywordEx2{

    String  getname()
    {
        return "Madhu";
    }

    public static void main(String args[])
    {
        ReturnkeywordEx2 obj1 = new ReturnkeywordEx2();
        String myname = obj1.getname();
        System.out.println(myname);
    }
}