import java.util.*;

public class butterFlyPattern {
	public static void main(String args[]) {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print("* ");
			}
			for(int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }
			for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
			
			System.out.println();
		}
		for(int i = n; i >= 1; i--) {

            // Left stars
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Spaces in middle
            for(int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }

            // Right stars
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
	}
	
}
