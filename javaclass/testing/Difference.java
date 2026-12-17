
import java.util.Scanner;

class Difference
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int p,q;

        System.out.println("Enter how many elemnets you want in first array");
        p=sc.nextInt();
        System.out.println("Enter how many elemnets you want in second array");
        q=sc.nextInt();


        int a[] = new int[p];
        int b[] = new int[q];

        System.out.println("Enter " +p+ " elements in first array:");
        for(int i = 0; i < p; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter" +q+ " elemnets in second array:");
        for(int i = 0; i < q; i++)
        {
            b[i] = sc.nextInt();
        }

        System.out.println("Difference");

        
        for(int i = 0; i < p; i++)
        {
            boolean found = false;

            for(int j = 0; j < q; j++)
            {
                if(a[i] == b[j])
                {
                    found = true;
                    break;
                }
            }

            if(found == false)
            {
                System.out.print(a[i] + " ");
            }
        }
        for(int i = 0; i < q; i++)
        {
            boolean found = false;

            for(int j = 0; j < p; j++)
            {
                if(b[i] == a[j])
                {
                    found = true;
                    break;
                }
            }

            if(found == false)
            {
                System.out.print(b[i] + " ");
            }
        }
    }
}
