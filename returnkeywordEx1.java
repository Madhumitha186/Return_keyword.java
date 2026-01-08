public class ReturnkeywordEx1{

    int sum(int a , int b)
    {
        int c = a+b;
        return c;
    }

    public static void main(String args[])
    {
    ReturnkeywordEx1 obj1 = new ReturnkeywordEx1();
    
    int sum = obj1.sum( 10 , 20);
    System.out.println(sum);
    }
}