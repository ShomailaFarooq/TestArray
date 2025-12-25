import java.util.*;
public class ArrayUtility {
	public void acceptData(int[][] arr) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter numbers");
		for(int i=0;i<arr.length;i++)
			for(int j=0;j<arr[0].length;j++)
				arr[i][j]=sc.nextInt();
		
	}

}
