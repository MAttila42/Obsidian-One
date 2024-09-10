public class ComplexMain {
	public static void main(String[] args) {
		Complex z = new Complex(3, 5);
		System.out.println(z.abs());

		Complex alpha = new Complex(3, 2);
		Complex beta = new Complex(1, 2);
		alpha.add(beta);
		System.out.println("re: " + alpha.re + "\tim: " + alpha.im);

		alpha.sub(beta);
		System.out.println("re: " + alpha.re + "\tim: " + alpha.im);

		alpha.mul(beta);
		System.out.println("re: " + alpha.re + "\tim: " + alpha.im);
	}
}
