package rental;

public class Car {
	private static final double MAX_PRICE = 500.0;
	private static final Car CAR_OF_THE_YEAR = new Car(
		"Alfa Romeo",
		"ABC 123",
		MAX_PRICE);
	
	private String brand;
	private String licensePlate;
	private double price;

	private Car(String brand, String licensePlate, double price) {
		this.brand = brand;
		this.licensePlate = licensePlate;
		this.price = price;
	}

	public double getPrice() {
		return this.price;
	}

	public boolean isCheaperThan(Car car) {
		return this.price < car.price;
	}

	public void decreasePrice() {
		if (this.price > 10) {
			this.price -= 10;
		}
	}

	public static Car make(String brand, String licensePlate, double price) {
		for (int i = 0; i < brand.length; i++) {
			if (!Character.isLetter(brand.charAt(i)) || brand.charAt(i) != ' ') {
				return null;
			}
		}
		if (!isValidLicensePlate(licensePlate)) {
			return null;
		}
		if (price < 0 || price > MAX_PRICE) {
			return null;
		}

		return new Car(brand, licensePlate, price);
	}

	private static boolean isValidLicensePlate(String licensePlate) {
		if (licensePlate.length() != 7) {
			return false;
		}
		
		for (int i = 0; i < 3; i++) {
			if (!Character.isUpperCase(licensePlate.charAt(i))) {
				return false;
			}
		}
		if (licensePlate.charAt(3) != ' ') {
			return false;
		}
		for (int i = 4; i < 7; i++) {
			if (!Character.isDigit(licensePlate.charAt(i))) {
				return false;
			}
		}

		return true;
	}
	
	@Override
	public String toString() {
		return ""; // TODO
	}
}
