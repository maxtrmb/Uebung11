package p1;

public class P1_main {

	public static void main(String[] args) {
		
		double a=3.5;
		int b=2;
		
		System.out.println(potRe(a,b));
		System.out.println(potIt(a,b));
	}
	
	
		public static double potRe(double a, int b) {
			
			if (b==0) {
				
				return 1;
				
			}
			
			else if(b==1) {
				
				return a;
				
			}
			
			else {
				
				return a*potRe(a, b-1);																																																					
				
			}
			
			
		}
		
		public static double potIt(double a, int b) {
			
			if(b==0) {
				
				return 1;
				
			}
			
			else {
			
				double ergebnis=1;
			
				for(int i=0;i<b;i++) {
				
				ergebnis *= a;
				
				}
				
				return ergebnis;
				
			}
			
		}
		
		// TODO Auto-generated method stub

}


