/*
 * 
 * A complex number has the form a + bi where a is the real part and
 * b is the imaginary part.
 * 
 */
import java.util.Scanner;


class Complex {
    private int real;  // Real part
    private int imag;  // Imaginary part

    // Constructor
    public Complex(int inReal, int inImag) {
        real = inReal;
        imag = inImag;
    }

    public int getReal() {
        return real;
    }

    public int getImag() {
        return imag;
    }

    // this = this + another
    public void add(Complex another) {
        real += another.real;  // a + c
        imag += another.imag;  // b + d
    }

    // this = this - another
    public void minus(Complex another) {
        real -= another.real;  // a - c
        imag -= another.imag;  // b - d
    }

    // this = this * another
    public void multiply(Complex another) {
        int newReal = real * another.real - imag * another.imag;  // a*c - b*d
        int newImag = imag * another.real + real * another.imag;  // b*c + a*d
        real = newReal;
        imag = newImag;
    }

    // this = this / another
    public void divide(Complex another) {
        if (another.real == 0 && another.imag == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        int denom = another.real * another.real + another.imag * another.imag;  // c*c + d*d
        int newReal = (real * another.real + imag * another.imag) / denom;  // (a*c + b*d) / (c*c + d*d)
        int newImag = (imag * another.real - real * another.imag) / denom;  // (b*c - a*d) / (c*c + d*d)
        real = newReal;
        imag = newImag;
    }

    // Return in "(real + imag'i')" format
    public String toString() {
        return "(" + real + " + " + imag + "i)";
    }
}
