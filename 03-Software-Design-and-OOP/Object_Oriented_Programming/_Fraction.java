/*
 * 
 * A class to describe Fraction. A fraction has two attributes:
 * numerator and denominator.
 * 
 */

 class Fraction {
    private int numer;
    private int denom;

    public Fraction(int numerator, int denominator) {
        this.numer = numerator;
        this.denom = denominator;
    }

    // Helper method to calculate GCD
    private int euclidGcd(int a, int b) {
        if (b == 0) return a;
        return euclidGcd(b, a % b);
    }

    // Simplify the fraction
    public Fraction simplify() {
        int gcd = euclidGcd(this.numer, this.denom);
        return new Fraction(this.numer / gcd, this.denom / gcd);
    }

    public boolean equals(Fraction other) {
        return this.numer * other.denom == this.denom * other.numer;
    }

    public boolean largerThan(Fraction other) {
        return this.numer * other.denom > this.denom * other.numer;
    }

    public Fraction add(Fraction other) {
        int commonDenom = this.denom * other.denom;
        int newNumer = this.numer * other.denom + other.numer * this.denom;
        return new Fraction(newNumer, commonDenom).simplify();
    }

    public Fraction minus(Fraction other) {
        int commonDenom = this.denom * other.denom;
        int newNumer = this.numer * other.denom - other.numer * this.denom;
        return new Fraction(newNumer, commonDenom).simplify();
    }

    public Fraction times(Fraction other) {
        int newNumer = this.numer * other.numer;
        int newDenom = this.denom * other.denom;
        return new Fraction(newNumer, newDenom).simplify();
    }

    public Fraction divide(Fraction other) {
        int newNumer = this.numer * other.denom;
        int newDenom = this.denom * other.numer;
        return new Fraction(newNumer, newDenom).simplify();
    }

    @Override
    public String toString() {
        if (this.numer < 0) {
            // If numerator is negative, print the sign in front of the fraction
            return this.numer + "/" + this.denom;
        } else if (this.denom < 0) {
            // If denominator is negative, move the sign to the numerator
            return "-" + this.numer + "/" + (-this.denom);
        }
        return this.numer + "/" + this.denom;
    }
    
}
