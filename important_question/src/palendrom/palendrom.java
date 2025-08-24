package palendrom;

public class palendrom {
    static int reversNumber(int num)
    {
        int revrse = 0;
        while (num > 0) {
        	int i=num%10;
            revrse = revrse * 10+i;
            num = num / 10;
        }
        return revrse;
    }
}
    // Main function
   