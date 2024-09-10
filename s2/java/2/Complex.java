public class Complex {
	public double re;
	public double im;

	public Complex(double re, double im) {
		this.re = re;
		this.im = im;
	}

	public double abs() {
		return Math.sqrt(re * re + im * im);
	}

	public Complex add(Complex c) {
		this.re += c.re;
		this.im += c.im;
		
		return this;
	}

	public Complex sub(Complex c) {
		this.re -= c.re;
		this.im -= c.im;
		
		return this;
	}

	public Complex mul(Complex c) {
		this.re *= c.re;
		this.im *= c.im;
		
		return this;
	}
}
