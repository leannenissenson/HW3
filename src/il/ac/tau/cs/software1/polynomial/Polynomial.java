package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	int degree;
	double[] coefficients; 

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.degree = 0; 
		this.coefficients = new double[] {0.0}; 
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		if (coefficients.length==0) { 
			this.coefficients = new double[]{0.0}; 
			this.degree = 0; 
		} 
		else {
		this.degree = coefficients.length - 1; 
		for (int i=this.degree; i>=0; i--) {
			if (coefficients[i]!=0|this.degree==0) {
				break; 
			}
			this.degree--;
		}
		this.coefficients = new double[this.degree+1];
		for (int i = 0; i<=this.degree; i++) {
			this.coefficients[i] = coefficients[i]; 

		}
	}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree; 
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n>this.degree|this.coefficients.length==0) {
			return 0.0; 
		}
		return this.coefficients[n]; 
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (this.coefficients.length==0&&c!=0) {
			this.coefficients = new double[] {0}; 
		}
		if (n<=this.degree) {
			this.coefficients[n] = c; 
		}
		if (c==0) {
			for (int i=this.coefficients.length-1; i>=0; i--) {
				if (this.coefficients[i] != 0|this.degree==0) {
					break; 
				}
				this.degree--; 
			}
			Polynomial polynom = new Polynomial(this.coefficients); 
			this.coefficients = polynom.coefficients; 
			this.degree = polynom.degree; 
		}
		if (n>this.degree&&c!=0) {
			double[] ArrayPolynom = new double[n+1]; 
			for (int i=0; i<=this.degree; i++) {
				ArrayPolynom[i] = this.coefficients[i];                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 
			}
			ArrayPolynom[n] = c;
			this.coefficients = ArrayPolynom; 
			this.degree = n; 
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {

		double[] coefficientsA = this.coefficients; 
		double[] coefficientsB = polynomial.coefficients; 

		if (this.degree < polynomial.degree) {
			coefficientsA = polynomial.coefficients; 
			coefficientsB = this.coefficients; 
		}

		int MaxDegree = Math.max(this.degree, polynomial.degree); 

		double[] ArrayPolynom = new double[MaxDegree+1];
		
		for (int i = 0; i<=MaxDegree; i++) {
			if (i<coefficientsB.length) {
				ArrayPolynom[i] = coefficientsA[i] + coefficientsB[i]; 
		
			} else {
				ArrayPolynom[i] = coefficientsA[i]; 
			}
		}

		return new Polynomial(ArrayPolynom); 
		
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] PolynomArray = new double[this.degree+1]; 
		for (int i=0; i<=this.degree; i++) {
			PolynomArray[i] = a*this.coefficients[i]; 
		}

		return new Polynomial(PolynomArray); 


	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double answer = 0.0;
		if (this.coefficients.length==0) {
			return 0.0; 
		}
		
		for (int i=0; i<=this.degree; i++) {
			answer = answer + this.coefficients[i]*(Math.pow(x, (double)i)); 
		}
		return answer; 
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length==0) {
			return new Polynomial(); 
		}
		double[] ArrayPolynom = new double[this.degree+1];
		for (int i=0; i<this.degree; i++) {
			ArrayPolynom[i] = (i+1)*this.coefficients[i+1]; 
		}
		return new Polynomial(ArrayPolynom); 
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial Derivation1 = this.getFirstDerivation(); 
		Polynomial Derivation2 = Derivation1.getFirstDerivation(); 
		double valueDervation1 = Derivation1.computePolynomial(x);
		double valueDervation2 = Derivation2.computePolynomial(x); 

		return (valueDervation1==0&&valueDervation2!=0);
	}
}
