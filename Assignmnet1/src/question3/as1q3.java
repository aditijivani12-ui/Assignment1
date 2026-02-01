package question3;

class Question3{
	
static int getMaxValue(int...arr1){
	int max=arr1[0];
	for(int i:arr1) {
		if(i>max) {
			max=i;
		}
	}
	return max;
  }
static int getMinValue(int...arr2) {
	int min=arr2[0];
	for(int j:arr2) {
		if(j<min) {
			min=j;
		}
	}
	return min;
}
}

public class as1q3 {
	public static void main(String[] args) {

		int max = Question3.getMaxValue(1,2,3);
		int min = Question3.getMinValue(1,2,3);
		System.out.println("The max value in the array is: "+max);
		System.out.println("The min value in the array is: "+min);
}
}






	

