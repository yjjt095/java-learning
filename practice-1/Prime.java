public class Prime {
	public static void main(String[] args) {
		int counter = 0;
		for(int i=101; i<=200; i++) {
			if(isPrime(i)) {
				System.out.print(i);
				counter++;
				if(counter % 10 == 0) {
					System.out.println();
				} else {
					System.out.print(" ");
				}
			}
		}
	}
	public static boolean isPrime(int num) {
		boolean result = true;
		for(int i=2; i<=Math.sqrt(num); i++) {
			if(num % i == 0) {
				result = false;
				break;
			}
		}
		return result;
	}
}
