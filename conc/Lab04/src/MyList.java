import java.util.ArrayList;
import java.util.List;

public class MyList {
    private ArrayList<Integer> numbers;

    public int getLength() {
        return this.numbers.size();
    }

    public List<Integer> getFirstHundred() {
        return this.numbers.subList(0, 100);
    }

    public MyList() {
        this.numbers = new ArrayList<>();
    }

    public synchronized void addNumber(int number) {
        this.numbers.add(number);
    }
}
