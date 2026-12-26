package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coefficients = new double[1];
		coefficients[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		for (int i = coefficients.length - 1; i >= 0; i--) {
			if (coefficients[i] != 0.0) {return i;}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if (n >= coefficients.length) {return 0.0;}
		else {return coefficients[n];}
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (n > coefficients.length - 1) {
			double[] new_coefficients = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {new_coefficients[i] = coefficients[i];}
			this.coefficients = new_coefficients;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		double[] bigger;
		double[] smaller;
		if (this.coefficients.length < polynomial.coefficients.length) {
			bigger = polynomial.coefficients.clone();
			smaller = this.coefficients; 
		}
		else {
			bigger = this.coefficients.clone();
			smaller = polynomial.coefficients;
		}
		
		for (int i = 0; i < smaller.length; i++) {bigger[i] += smaller[i];}
		return new Polynomial(bigger);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		Polynomial new_Polynomial = new Polynomial(this.coefficients);  //makes a copy of this.coefficients array
		for (int i = 0; i < new_Polynomial.coefficients.length; i++) {
			new_Polynomial.coefficients[i] *= a;
		}
		return new_Polynomial;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double result = 0.0;
		for (int i = 0; i < this.coefficients.length; i++) {result += coefficients[i]*Math.pow(x, i);}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		if (this.coefficients.length == 1) {return new Polynomial(new double[] {0.0});}
		else {
			double[] new_coefficients = new double[this.coefficients.length - 1];
			for (int i = 1; i < this.coefficients.length; i++) {new_coefficients[i - 1] = i * this.coefficients[i];}
			return new Polynomial(new_coefficients);
		}
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial first_der = this.getFirstDerivation();
		Polynomial second_der = first_der.getFirstDerivation();
        return first_der.computePolynomial(x) == 0.0 && second_der.computePolynomial(x) != 0.0;
	}
}
