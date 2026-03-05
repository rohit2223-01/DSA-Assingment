import java.util.Scanner;
 class PascalTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number : ");
        int num = sc.nextInt();

        for(int i = 0; i < num; i++) {
            int temp = 1;

            for(int j = 0; j <= i; j++) {
                System.out.print(temp + " ");
                temp = temp * (i - j) / (j + 1);
            }

            System.out.println();
        }

        System.out.println();
    }
}
// output :

// Enter number : 5
// 1 
// 1 1 
// 1 2 1 
// 1 3 3 1 
// 1 4 6 4 1 
