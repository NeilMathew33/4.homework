import java.util.Scanner;

public class Main {

    static int findArea(int length, int width)
    {
        int area=length*width;
        return area;
    }

    public static void main(String[] args)
    {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter length");
        int length=scanner.nextInt();

        System.out.println("Enter width");
        int width=scanner.nextInt();

        int result=findArea(length,width);
        System.out.println(result);
    }

}