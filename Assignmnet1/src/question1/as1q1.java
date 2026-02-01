package question1;

class add{
int sum=0;
 int getSum(int N) {
	
	for(int i=1;i<=N;i++) {
		sum=sum+i;
	}
	return sum;
}
}

public class as1q1 {
	public static void main(String[] args) {
		add s = new add();
		int result =s.getSum(5);
		System.out.println(result);
	}

}




	
