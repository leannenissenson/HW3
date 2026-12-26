package il.ac.tau.cs.software1.polynomial;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Part A (Questions 1 - 6).
 * These are the examples from the assignment document, and not much more: passing them does
 * not guarantee a full grade. You are welcome to add tests of your own.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class PolynomialTest {

    // Numbers of type double are compared up to a tiny difference
    private static final double EPSILON = 1e-9;

    // Checks that the coefficients of p are exactly the given ones, starting from x^0
    private static void assertCoefficients(Polynomial p, double... expected) {
        assertNotNull(p, "the method returned null instead of a polynomial");
        for (int n = 0; n < expected.length; n++) {
            assertEquals(expected[n], p.getCoefficient(n), EPSILON, "the coefficient of x^" + n);
        }
        assertEquals(0.0, p.getCoefficient(expected.length), EPSILON,
                "the coefficient of x^" + expected.length);
    }

    // ------------------------------------------------------------ Question 1

    @Test
    void q1_coefficientsAndDegree() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0}); // 1 + 2x + 3x^2

        assertEquals(2, p.getDegree());
        assertCoefficients(p, 1.0, 2.0, 3.0);
        assertEquals(0.0, p.getCoefficient(7), EPSILON);

        Polynomial zero = new Polynomial();
        assertEquals(0, zero.getDegree());
        assertEquals(0.0, zero.getCoefficient(0), EPSILON);
    }

    @Test
    void q1_degreeIgnoresZeroCoefficients() {
        // 4 + 5x + 0x^2 + 0x^3 is a polynomial of degree 1
        assertEquals(1, new Polynomial(new double[]{4.0, 5.0, 0.0, 0.0}).getDegree());
        // A constant is a polynomial of degree 0
        assertEquals(0, new Polynomial(new double[]{7.0}).getDegree());
    }
    // ------------------------------------------------------------ Question 1

    @Test
    void q1_allZeroAndEmptyArraysHaveDegreeZero() {
        Polynomial allZeros = new Polynomial(new double[]{0.0, 0.0, 0.0});
        assertEquals(0, allZeros.getDegree());
        assertCoefficients(allZeros, 0.0);

        Polynomial empty = new Polynomial(new double[]{});
        assertEquals(0, empty.getDegree());
        assertCoefficients(empty, 0.0);
    }

    @Test
    void q1_negativeAndSparseCoefficients() {
        Polynomial p = new Polynomial(new double[]{-1.5, 0.0, 0.0, -4.0});
        assertEquals(3, p.getDegree());
        assertCoefficients(p, -1.5, 0.0, 0.0, -4.0);
    }

    // ------------------------------------------------------------ Question 2

    @Test
    void q2_setLeadingCoefficientToZeroLowersDegree() {
        Polynomial p = new Polynomial(new double[]{3.0, 0.0, 0.0, 5.0}); // 3 + 5x^3
        p.setCoefficient(3, 0.0); // now just 3
        assertEquals(0, p.getDegree());
        assertCoefficients(p, 3.0);

        p.setCoefficient(0, 0.0); // now zero polynomial
        assertEquals(0, p.getDegree());
        assertCoefficients(p, 0.0);
    }

    @Test
    void q2_setCoefficientOnZeroPolynomial() {
        Polynomial p = new Polynomial();
        p.setCoefficient(5, 0.0); // setting a zero beyond degree keeps degree 0
        assertEquals(0, p.getDegree());

        p.setCoefficient(4, -2.0); // -2x^4
        assertEquals(4, p.getDegree());
        assertCoefficients(p, 0.0, 0.0, 0.0, 0.0, -2.0);
    }

    // ------------------------------------------------------------ Question 2

    @Test
    void q2_setCoefficientGrowAndCollapseAcrossGaps() {
        Polynomial p = new Polynomial(); // 0
        p.setCoefficient(6, 1.0);      // x^6
        p.setCoefficient(3, 2.0);      // 2x^3 + x^6
        assertEquals(6, p.getDegree());

        p.setCoefficient(6, 0.0);      // drops over 0x^5, 0x^4 straight to degree 3
        assertEquals(3, p.getDegree());
        assertCoefficients(p, 0.0, 0.0, 0.0, 2.0);

        p.setCoefficient(3, 0.0);      // drops straight to zero polynomial
        assertEquals(0, p.getDegree());
        assertCoefficients(p, 0.0);
    }

    @Test
    void q2_setCoefficientOverwriteExistingTerm() {
        Polynomial p = new Polynomial(new double[]{1.0, 0.0, 3.0});
        p.setCoefficient(2, -5.0);
        assertEquals(2, p.getDegree());
        assertCoefficients(p, 1.0, 0.0, -5.0);

        p.setCoefficient(2, 0.0);
        assertEquals(0, p.getDegree());
        assertCoefficients(p, 1.0);
    }

    // ------------------------------------------------------------ Question 3

    @Test
    void q3_addsMultipleLeadingTermsCancelLeavingGaps() {
        // x^3 + (-x - x^3) = -x (degree drops from 3 to 1)
        Polynomial a = new Polynomial(new double[]{0.0, 0.0, 0.0, 1.0});
        Polynomial b = new Polynomial(new double[]{0.0, -1.0, 0.0, -1.0});
        Polynomial sum1 = a.adds(b);
        assertEquals(1, sum1.getDegree());
        assertCoefficients(sum1, 0.0, -1.0);

        // (1 + 2x^2 + 3x^3 + 4x^4) + (-3x^3 - 4x^4) = 1 + 2x^2 (degree drops from 4 to 2)
        Polynomial c = new Polynomial(new double[]{1.0, 0.0, 2.0, 3.0, 4.0});
        Polynomial d = new Polynomial(new double[]{0.0, 0.0, 0.0, -3.0, -4.0});
        Polynomial sum2 = c.adds(d);
        assertEquals(2, sum2.getDegree());
        assertCoefficients(sum2, 1.0, 0.0, 2.0);

        // x^5 + (1 - x^5) = 1 (degree drops from 5 to 0)
        Polynomial e = new Polynomial(new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 1.0});
        Polynomial f = new Polynomial(new double[]{1.0, 0.0, 0.0, 0.0, 0.0, -1.0});
        Polynomial sum3 = e.adds(f);
        assertEquals(0, sum3.getDegree());
        assertCoefficients(sum3, 1.0);
    }

    @Test
    void q3_mutatingResultDoesNotAffectOriginals() {
        Polynomial p1 = new Polynomial(new double[]{1.0, 2.0, 3.0});
        Polynomial p2 = new Polynomial(new double[]{4.0, 5.0});

        Polynomial sum = p1.adds(p2);
        sum.setCoefficient(0, 999.0);
        sum.setCoefficient(5, 888.0);
        assertCoefficients(p1, 1.0, 2.0, 3.0);
        assertCoefficients(p2, 4.0, 5.0);

        Polynomial scaled = p1.multiply(2.0);
        scaled.setCoefficient(1, -999.0);
        assertCoefficients(p1, 1.0, 2.0, 3.0);
    }

    @Test
    void q3_multiplyByZeroThenAdd() {
        Polynomial p = new Polynomial(new double[]{0.0, 0.0, 5.0});
        Polynomial zero = p.multiply(0.0);
        assertEquals(0, zero.getDegree());
        assertCoefficients(zero, 0.0);

        assertEquals(2, p.adds(zero).getDegree());
        assertCoefficients(p.adds(zero), 0.0, 0.0, 5.0);
    }

    // ------------------------------------------------------------ Question 4

    @Test
    void q4_computePolynomialAfterDegreeDrop() {
        // x^3 + (-x - x^3) = -x
        Polynomial p = new Polynomial(new double[]{0.0, 0.0, 0.0, 1.0})
                .adds(new Polynomial(new double[]{0.0, -1.0, 0.0, -1.0}));
        assertEquals(-3.5, p.computePolynomial(3.5), EPSILON);
        assertEquals(2.0, p.computePolynomial(-2.0), EPSILON);
        assertEquals(0.0, p.computePolynomial(0.0), EPSILON);
    }

    // ------------------------------------------------------------ Question 5

    @Test
    void q5_repeatedDerivativesDownToZero() {
        Polynomial p = new Polynomial(new double[]{1.0, 0.0, 0.0, 1.0}); // 1 + x^3

        Polynomial d1 = p.getFirstDerivation();  // 3x^2
        assertEquals(2, d1.getDegree());
        assertCoefficients(d1, 0.0, 0.0, 3.0);

        Polynomial d2 = d1.getFirstDerivation(); // 6x
        assertEquals(1, d2.getDegree());
        assertCoefficients(d2, 0.0, 6.0);

        Polynomial d3 = d2.getFirstDerivation(); // 6
        assertEquals(0, d3.getDegree());
        assertCoefficients(d3, 6.0);

        Polynomial d4 = d3.getFirstDerivation(); // 0
        assertEquals(0, d4.getDegree());
        assertCoefficients(d4, 0.0);

        Polynomial d5 = d4.getFirstDerivation(); // 0
        assertEquals(0, d5.getDegree());
        assertCoefficients(d5, 0.0);
    }

    // ------------------------------------------------------------ Question 6

    @Test
    void q6_isExtremaAfterCancellationAndZeroSecondDerivative() {
        // x^3 + (x^2 - 2x - x^3) = x^2 - 2x -> minimum at x = 1
        Polynomial p = new Polynomial(new double[]{0.0, 0.0, 0.0, 1.0})
                .adds(new Polynomial(new double[]{0.0, -2.0, 1.0, -1.0}));
        assertEquals(2, p.getDegree());
        assertTrue(p.isExtrema(1.0));
        assertFalse(p.isExtrema(0.0));

        // x^4: f'(0) = 0 and f''(0) = 0, so the second-derivative test returns false
        Polynomial quartic = new Polynomial(new double[]{0.0, 0.0, 0.0, 0.0, 1.0});
        assertFalse(quartic.isExtrema(0.0));
    }

    @Test
    void q2_setMiddleCoefficientDoesNotChangeDegree() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});
        p.setCoefficient(1, 0.0);
        assertEquals(2, p.getDegree());
        assertCoefficients(p, 1.0, 0.0, 3.0);
    }

    // ------------------------------------------------------------ Question 3

    @Test
    void q3_multiplyByNegativeAndZeroPolynomial() {
        Polynomial p = new Polynomial(new double[]{2.0, -4.0, 6.0});
        Polynomial scaled = p.multiply(-0.5);
        assertCoefficients(scaled, -1.0, 2.0, -3.0);
        assertEquals(2, scaled.getDegree());
        assertCoefficients(p, 2.0, -4.0, 6.0);

        Polynomial zero = new Polynomial().multiply(7.0);
        assertEquals(0, zero.getDegree());
        assertCoefficients(zero, 0.0);
    }

    @Test
    void q3_addsCancelsCompletelyToZeroPolynomial() {
        Polynomial p = new Polynomial(new double[]{1.0, -2.0, 3.0});
        Polynomial sum = p.adds(p.multiply(-1.0));
        assertEquals(0, sum.getDegree());
        assertCoefficients(sum, 0.0);
    }

    @Test
    void q3_addsWithZeroPolynomial() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});
        Polynomial zero = new Polynomial();

        assertCoefficients(p.adds(zero), 1.0, 2.0, 3.0);
        assertCoefficients(zero.adds(p), 1.0, 2.0, 3.0);
    }

    // ------------------------------------------------------------ Question 4

    @Test
    void q4_computePolynomialConstantAndNegativeValues() {
        Polynomial constant = new Polynomial(new double[]{7.5});
        assertEquals(7.5, constant.computePolynomial(-10.0), EPSILON);
        assertEquals(7.5, constant.computePolynomial(0.0), EPSILON);
        assertEquals(7.5, constant.computePolynomial(4.2), EPSILON);

        // -2 + 0x + x^3 at x = -2 is -2 - 8 = -10
        Polynomial p = new Polynomial(new double[]{-2.0, 0.0, 0.0, 1.0});
        assertEquals(-10.0, p.computePolynomial(-2.0), EPSILON);
    }

    // ------------------------------------------------------------ Question 5

    @Test
    void q5_derivativeEdgeCases() {
        // Zero polynomial -> zero polynomial
        Polynomial zeroDeriv = new Polynomial().getFirstDerivation();
        assertEquals(0, zeroDeriv.getDegree());
        assertCoefficients(zeroDeriv, 0.0);

        // Linear: 5 + 3x -> 3
        Polynomial linearDeriv = new Polynomial(new double[]{5.0, 3.0}).getFirstDerivation();
        assertEquals(0, linearDeriv.getDegree());
        assertCoefficients(linearDeriv, 3.0);

        // Cubic with gaps: 2x^3 -> 6x^2
        Polynomial cubicDeriv = new Polynomial(new double[]{0.0, 0.0, 0.0, 2.0}).getFirstDerivation();
        assertEquals(2, cubicDeriv.getDegree());
        assertCoefficients(cubicDeriv, 0.0, 0.0, 6.0);
    }

    // ------------------------------------------------------------ Question 6

    @Test
    void q6_isExtremaMaximum() {
        // -x^2 + 4x has a local maximum at x = 2
        Polynomial p = new Polynomial(new double[]{0.0, 4.0, -1.0});
        assertTrue(p.isExtrema(2.0));
        assertFalse(p.isExtrema(0.0));
        assertFalse(p.isExtrema(-2.0));
    }

    @Test
    void q6_isExtremaMultipleExtremaAndInflection() {
        // x^3 - 3x: f'(x) = 3x^2 - 3 = 0 at x = -1 (max) and x = 1 (min); inflection at x = 0
        Polynomial p = new Polynomial(new double[]{0.0, -3.0, 0.0, 1.0});
        assertTrue(p.isExtrema(-1.0));
        assertTrue(p.isExtrema(1.0));
        assertFalse(p.isExtrema(0.0));
        assertFalse(p.isExtrema(2.0));
    }

    @Test
    void q6_isExtremaConstantAndLinearAreFalse() {
        Polynomial constant = new Polynomial(new double[]{5.0});
        assertFalse(constant.isExtrema(0.0));
        assertFalse(constant.isExtrema(3.0));

        Polynomial linear = new Polynomial(new double[]{1.0, 2.0});
        assertFalse(linear.isExtrema(0.0));
        assertFalse(linear.isExtrema(-0.5));
    }
    

    @Test
    void q1_constructorKeepsItsOwnCopyOfTheArray() {
        double[] coefficients = {1.0, 2.0, 3.0};
        Polynomial p = new Polynomial(coefficients);

        coefficients[1] = 100.0;

        assertEquals(2.0, p.getCoefficient(1), EPSILON);
    }

    // ------------------------------------------------------------ Question 2

    @Test
    void q2_setCoefficient() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

        p.setCoefficient(1, 5.0); // 1 + 5x + 3x^2

        assertCoefficients(p, 1.0, 5.0, 3.0);
        assertEquals(2, p.getDegree());
    }

    @Test
    void q2_setCoefficientBeyondTheDegree() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

        p.setCoefficient(5, 2.5); // 1 + 2x + 3x^2 + 2.5x^5
        assertCoefficients(p, 1.0, 2.0, 3.0, 0.0, 0.0, 2.5);
        assertEquals(5, p.getDegree());

        p.setCoefficient(5, 0.0); // 1 + 2x + 3x^2 again
        assertEquals(2, p.getDegree());
    }

    // ------------------------------------------------------------ Question 3

    @Test
    void q3_multiply() {
        Polynomial p2 = new Polynomial(new double[]{1.0, 2.0, 3.0});

        Polynomial p3 = p2.multiply(2.0); // 2 + 4x + 6x^2

        assertCoefficients(p3, 2.0, 4.0, 6.0);
        assertCoefficients(p2, 1.0, 2.0, 3.0); // p2 itself is not changed
        assertEquals(0, p2.multiply(0.0).getDegree()); // the zero polynomial
    }

    @Test
    void q3_adds() {
        Polynomial p2 = new Polynomial(new double[]{1.0, 2.0, 3.0});
        Polynomial p3 = new Polynomial(new double[]{2.0, 4.0, 6.0});

        Polynomial p4 = p2.adds(p3); // 3 + 6x + 9x^2

        assertCoefficients(p4, 3.0, 6.0, 9.0);
        assertEquals(2, p4.getDegree());
        assertCoefficients(p2, 1.0, 2.0, 3.0); // p2 and p3 are not changed
        assertCoefficients(p3, 2.0, 4.0, 6.0);
    }

    @Test
    void q3_addsPolynomialsOfDifferentDegrees() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

        // (1 + 2x + 3x^2) + (1 + x) = 2 + 3x + 3x^2
        assertCoefficients(p.adds(new Polynomial(new double[]{1.0, 1.0})), 2.0, 3.0, 3.0);
        assertCoefficients(new Polynomial(new double[]{1.0, 1.0}).adds(p), 2.0, 3.0, 3.0);

        // The highest powers may cancel out: (1 + 2x + 3x^2) + (-3x^2) = 1 + 2x
        assertEquals(1, p.adds(new Polynomial(new double[]{0.0, 0.0, -3.0})).getDegree());
    }

    // ------------------------------------------------------------ Question 4

    @Test
    void q4_computePolynomial() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0}); // 1 + 2x + 3x^2

        assertEquals(34.0, p.computePolynomial(3.0), EPSILON);
        assertEquals(1.0, p.computePolynomial(0.0), EPSILON);
        assertEquals(2.0, p.computePolynomial(-1.0), EPSILON);
        assertEquals(2.75, p.computePolynomial(0.5), EPSILON);
        assertEquals(0.0, new Polynomial().computePolynomial(3.0), EPSILON);
    }

    // ------------------------------------------------------------ Question 5

    @Test
    void q5_getFirstDerivation() {
        Polynomial p4 = new Polynomial(new double[]{3.0, 6.0, 9.0}); // 3 + 6x + 9x^2

        Polynomial p5 = p4.getFirstDerivation(); // 6 + 18x

        assertCoefficients(p5, 6.0, 18.0);
        assertEquals(1, p5.getDegree());
        assertCoefficients(p4, 3.0, 6.0, 9.0); // p4 itself is not changed
    }

    @Test
    void q5_derivativeOfAConstantIsTheZeroPolynomial() {
        Polynomial derivative = new Polynomial(new double[]{7.0}).getFirstDerivation();

        assertEquals(0, derivative.getDegree());
        assertEquals(0.0, derivative.getCoefficient(0), EPSILON);
    }

    // ------------------------------------------------------------ Question 6

    @Test
    void q6_isExtrema() {
        // x^2 - 2x has a minimum at x = 1: its first derivative is 2x - 2, and its second is 2
        Polynomial parabola = new Polynomial(new double[]{0.0, -2.0, 1.0});
        assertTrue(parabola.isExtrema(1.0));
        assertFalse(parabola.isExtrema(0.0));

        // x^3: both derivatives are 0 at x = 0, so according to our test it is not an extremum
        Polynomial cubic = new Polynomial(new double[]{0.0, 0.0, 0.0, 1.0});
        assertFalse(cubic.isExtrema(0.0));
    }
}
