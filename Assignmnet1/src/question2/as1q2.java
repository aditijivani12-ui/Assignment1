package question2;

import java.util.Scanner;

class Question2{
	
int getMaxArray(){
	System.out.println("Enter array length");
Scanner sc = new Scanner(System.in);

int j = sc.nextInt();
int[] arr = new int [j];
for (int k=0;k<j;k++) {
	System.out.println("Enter element number"+k);
	arr[k]=sc.nextInt();
}

for(int m=0;m<j;m++) {
	System.out.print(arr[m]+" ");
}
	int max = arr[0];
  for(int i:arr) {
	  if(i>max) {
		  max=i;
	  }
  }
  return max;
}
}
public class as1q2 {
	public static void main(String[] args) {

		Question2 st = new Question2();
		int max = st.getMaxArray();
		System.out.println("The max value in the array is: "+max);
}

}




	