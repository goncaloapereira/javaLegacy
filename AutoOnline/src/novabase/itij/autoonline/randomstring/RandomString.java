package novabase.itij.autoonline.randomstring;

public class RandomString {

	private RandomString() {
		
	}
	
	private static String randomstring(int lo, int hi) {
		int n = rand(lo, hi);
		byte b[] = new byte[n];
		int r = 0;
		for (int i = 0; i < n; i++) {
			if ((i == 4) || (i == 9)){
				b[i] = '-';
			}
			else{
				r = rand('0', '9');
				b[i] = (byte) r;
			}	
		}
		
		return new String(b);
	}

	private static int rand(int lo, int hi) {

		int n = hi - lo + 1;

		java.util.Random rn = new java.util.Random();

		int i = rn.nextInt() % n;
		if (i < 0)
			i = -i;

		return lo + i;

	}

	public static String generate(int strLength) {
		return randomstring(strLength, strLength);
	}

}
