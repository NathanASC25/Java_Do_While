public class Main {
    public static void main(String[] args){
        int numTrial1 = 1;
	int repsTrial1 = 0;
	do {
            numTrial1--;
	    repsTrial1++;
	}
	while (numTrial1 > 1);

	System.out.printf("\nThe value of num is: %d\n", numTrial1);
	System.out.printf("\nThe value of reps is: %d\n", repsTrial1);
	int numTrial2 = 1;
	int repsTrial2 = 0;
	while (numTrial2 > 1){
            numTrial2--;
	    repsTrial2++;
	}
	System.out.printf("\nThe value of num is: %d\n", numTrial2);
	System.out.printf("\nThe value of reps is: %d\n", repsTrial2);
    }
    /* Do-While vs. While
     *
     * Do-While runs at least 1
     *
     * While loop runs at least 0
     *
     * Trial 1:
     * 
     * int numTrial1 = 1;
     * int repsTrial1 = 0;
     * do {
     *     numTrial1--;
     *     repsTrial1++;
     * } while (num > 1);
     * 
     * values: numTrial1 == 0, repsTrial1 == 1
     *
     * Trial 2:
     *
     * int numTrial2 = 1;
     * int repsTrial2 = 0;
     * while () {
     *     numTrial2--;
     *     repsTrial2++;
     * }
     * 
     * values: numTrial2 == 1, repsTrial2 == 0
     * */
}
