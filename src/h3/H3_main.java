package h3;

public class H3_main {

	public static void main(String[] args) {
	int i = 140;
	int j = 150;
	int k = 22;
	k = -10;
		if(statement1(i,j) && !statement2(i) && !statement3(j)) {
			k = 1;
		}
		if(statement1(i,j) && statement2(i) && !statement3(j)) {
			k = 2;
		}
		if(statement1(i,j) && statement2(i) && statement3(j)) {
			k = 3;
		}
		if(!statement1(i,j) && !statement2(i) && !statement3(j)) {
			k = 4;
		}
		System.out.println(k);
	}
	
	public static Boolean statement1( int i,int j) {
		if(i > j) {
			return true;
		}
		return false;
	}
	public static Boolean statement2(int i) {
		if(i > 200) {
			return true;
		}
		return false;
	}
	public static Boolean statement3(int j) {
		if(j > 100) {
			return true;
		}
		return false;
	}
}
