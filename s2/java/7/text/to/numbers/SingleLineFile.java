package text.to.numbers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SingleLineFile {
	public static int addNumbers(String fileName) throws IOException {
		try (
			BufferedReader br = new BufferedReader(new FileReader(fileName));
		) {
			String line = br.readLine();
			if (line == null)
				throw new IllegalArgumentException("Empty file");

			String[] words = line.split(" ");
			int sum = 0;

			for (String word : words) {
				try {
					sum += Integer.parseInt(word);
				} catch (Exception e) {
					System.err.println(word);
				}
			}

			return sum;
		}
	}
}
