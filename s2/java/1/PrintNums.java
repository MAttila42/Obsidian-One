public class PrintNums {
	public static void main(String[] args){
		int n1 = Integer.parseInt(args[0]);
		int n2 = Integer.parseInt(args[1]);
		for (int i = n1; i < n2; i++) {
			System.out.println(i / 2.);
		}
		System.out.println(args.length);
	}
}
