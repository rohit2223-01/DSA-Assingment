import java.util.*;
class DoubleNumberPyramid{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number : ");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++){

			for(int j=1;j<=n-i;j++){
				System.out.print(" ");	
			}
			
			for(int p=1;p<=i;p++){
				System.out.print(p+" ");
			}
			System.out.println();
		}
		for(int i=n-1;i>=1;i--){
			for(int p=1;p<=n-i;p++){
				System.out.print(" ");	
			}
			for(int j=1;j<=i;j++){
				System.out.print(j+" ");
			}
			System.out.println();

		}
	
	}
}
// output : 

// Enter Number : 5
//     1 
//    1 2 
//   1 2 3 
//  1 2 3 4 
// 1 2 3 4 5 
//  1 2 3 4 
//   1 2 3 
//    1 2 
//     1 