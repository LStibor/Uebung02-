package h2;

public class H2_main {
	
	public static void main(String[] args) {
		int i = 21;
		int j = 27;
		int k = 29;
		
		int min = 0;
		int max = 0;
		
		int[] temp = new int[3];
		temp[0] = i;
		if(j > temp[0]) {
			temp[1] = j;
		}else {
			temp[0] = j;
			temp[1] = i;
		}
		if(k > temp[0]) {
			if(k > temp[1]) {
				temp[2] = k;
			}else {
				temp[2] = temp[1];
				temp[1] = k;
			}
		}else {
			temp[2] = temp[1];
			temp[1] = temp[0];
			temp[0] = k;
		}
		min = temp[0];
		max = temp[2];
		System.out.println(min);
		System.out.println(max);
	}

}
