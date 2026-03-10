import java.util.Scanner;
class Fibonacci{
	public static int fibo(int n){
	if(n<=2){
		return n;
		}
	int dp[]=new int [n+1];
	dp[1]=0;
	dp[2]=2;
	for(int i=3;i<=n;i++){
		dp[i]=dp[i-1]+dp[i-2];
		}
	return dp[n-1]; 
	}
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("Enter a number:");
		System.out.println(fibo(n));
		}
	}