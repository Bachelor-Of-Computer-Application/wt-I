import java.util.Scanner;

class sum{
    private float fn, sn;

    public void netdata(float fn, float sn){
        this.fn=fn;
        this.sn=sn;
    }

    public float getSum(){
        float sum=fn+sn;
        return sum;
    }
}

public class SumDemo{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the  first number");
        float m=sc.nextFloat();
        System.out.println("Enter the second number");
        float n =sc.nextFloat();
        sum n=new Sum();
        s.netdata(m,n);
        float total=s.getSum();
        System.out.println("The sum of two numbers is: "+total);
        sc.close();
    }
}
