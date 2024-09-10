public class Demo {
	public static void main(String[] args) {
		int[] ints = new int[] {1, 2, 3, 4, 5, 6};
		Foo f = new Foo(ints);
		f.printArray();

		ints[2] = 123;
		f.printArray();

		System.out.println("-----");
		f.getArray()[4] = 987;
		f.printArray();
		printArray(ints);
	}
	
	public static void printArray(int[] arr) {
		for (int i : arr) {
			System.out.print(i + " ");
		}
		System.out.println();
	}
}
