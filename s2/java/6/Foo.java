public class Foo {
	private int[] array;

	public Foo(int[] arr) {
		this.array = arr.clone();
	}

	public int[] getArray() {
		return this.array.clone();
	}

	public void printArray() {
		for (int i : this.array) {
			System.out.print(i + " ");
		}
		System.out.println();
	}
}
