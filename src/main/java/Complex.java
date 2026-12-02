public class Complex {
    private final Rational real;
    private final Rational imaginary;

    public Complex(Rational real, Rational imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public Complex add(Complex other) {
        return new Complex(real.add(other.real), imaginary.add(other.imaginary));
    }

    public Complex multiply(Complex other) {
        Rational r = real.multiply(other.real)
                .subtract(imaginary.multiply(other.imaginary));
        Rational i = real.multiply(other.imaginary)
                .add(imaginary.multiply(other.real));
        return new Complex(r, i);
    }

    @Override
    public String toString() {
        if (imaginary.signum() < 0) {
            return real + " - " + imaginary.multiply(new Rational(-1)) + "i";
        }
        return real + " + " + imaginary + "i";
    }
}
