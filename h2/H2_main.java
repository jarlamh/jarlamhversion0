package h2;

public class H2_main {

	public static void main(String[] args) {
		
        int i = 16;
        int j = 9;
        int k = 24;
        int min;
        int max;

       
        if (i < j && i < k) {
            min = i;
        } else if (j < i && j < k) {
            min = j;
        } else {
            min = k;
        }


        if (i > j && i > k) {
            max = i;
        } else if (j > i && j > k) {
            max = j;
        } else {
            max = k;
        }


        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
	}

}
