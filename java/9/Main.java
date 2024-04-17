import util.Pair;

public class Main {
	public static void main(String[] args) {
		Pair<String> stringPair = new Pair<>("alma", "pite");
		Pair<Integer> intPair = new Pair<>(1, 2);
		Pair<Pair<Double>> doublePairPair = new Pair<>(new Pair<>(1.42, 3.41), new Pair<>(3.14, 4.26));

		System.out.println(stringPair);
		System.out.println(intPair);
		System.out.println(doublePairPair);
		System.out.println(doublePairPair.getFirst());
		System.out.println(doublePairPair.getSecond());
	}
}
