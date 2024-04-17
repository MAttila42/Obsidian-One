package data.structure;

import java.util.*;

public class MultiSet<E> {
	private HashMap<E, Integer> elemToCount;

	public MultiSet(E[] items) {
		this.elemToCount = new HashMap<>();
		for (E item : items) {
			add(item);
		}
	}

	public int add(E item) {
		if (this.elemToCount.containsKey(item)) {
			Integer value = this.elemToCount.get(item);
			value++;
			this.elemToCount.put(item, value);
			return value;
		} else {
			this.elemToCount.put(item, 1);
			return 1;
		}
	}

	public int getCount(E item) {
		return this.elemToCount.get(item);
	}

	public MultiSet<E> intersect(MultiSet<E> a) {

	}

	public int size() {

	}
}
