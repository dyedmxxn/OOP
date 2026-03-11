public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setDenominator(int denominator) {
        if(denominator == 0) {
            System.out.println("Denominator cannot be equal to 0! Defaulting to 1 instead");
            this.denominator = 1;
        }
        else {
            this.denominator = denominator;
        }
    }

    public void show() {
        System.out.printf("%d/%d\n", this.numerator, this.denominator);
    }

    public Fraction addition(Fraction other) {
        int sumNumerator;
        int sumDenominator;
        int otherDenominator = other.getDenominator();
        int otherNumerator = other.getNumerator();
        int thisNumerator = this.numerator;
        if(this.denominator == otherDenominator) {
            sumNumerator = thisNumerator + other.getNumerator();
            sumDenominator = this.denominator;
            System.out.printf("%d/%d + %d/%d = %d/%d\n", thisNumerator, this.denominator, otherNumerator, otherDenominator, sumNumerator, sumDenominator);
            System.out.printf("\n");
            Fraction result = new Fraction(sumNumerator, sumDenominator);
            return result;
        }
        else {
            //Copy original values for calculations
            int originalThisNumerator = this.numerator;
            int originalOtherNumerator = other.getNumerator();

            //Calculate
            thisNumerator = originalThisNumerator * other.getDenominator();
            otherNumerator = originalOtherNumerator * this.denominator;

            sumNumerator = thisNumerator + otherNumerator;
            sumDenominator = other.getDenominator() * this.denominator;

            System.out.printf("%d/%d + %d/%d = %d/%d\n", originalThisNumerator, this.denominator, originalOtherNumerator, otherDenominator, sumNumerator, sumDenominator);
            System.out.printf("\n");
            Fraction result = new Fraction(sumNumerator, sumDenominator);
            return result;
        }
    }

    public Fraction subtraction(Fraction other) {
        int subNumerator;
        int subDenominator;
        int otherDenominator = other.getDenominator();
        int otherNumerator = other.getNumerator();
        int thisNumerator = this.numerator;
        if(this.denominator == otherDenominator) {
            subNumerator = thisNumerator - other.getNumerator();
            subDenominator = this.denominator;
            System.out.printf("%d/%d - %d/%d = %d/%d\n", thisNumerator, this.denominator, otherNumerator, otherDenominator, subNumerator, subDenominator);
            System.out.printf("\n");
            Fraction result = new Fraction(subNumerator, subDenominator);
            return result;
        }
        else {
            //Copy original values for calculations
            int originalThisNumerator = thisNumerator;
            int originalOtherNumerator = other.getNumerator();

            //Calculate
            thisNumerator = originalThisNumerator * other.getDenominator();
            otherNumerator = originalOtherNumerator * this.denominator;

            subNumerator = thisNumerator - otherNumerator;
            subDenominator = other.getDenominator() * this.denominator;

            System.out.printf("%d/%d - %d/%d = %d/%d\n", originalThisNumerator, this.denominator, originalOtherNumerator, otherDenominator, subNumerator, subDenominator);
            System.out.printf("\n");
            Fraction result = new Fraction(subNumerator, subDenominator);
            return result;
        }
    }

    public Fraction multiplication(Fraction other) {
        int multNumerator = this.numerator * other.getNumerator();
        int multDenominator = this.denominator * other.getDenominator();
        System.out.printf("%d/%d * %d/%d = %d/%d\n", this.numerator, this.denominator, other.getNumerator(), other.getDenominator(), multNumerator, multDenominator);
        System.out.printf("\n");
        Fraction result = new Fraction(multNumerator, multDenominator);
        return result;
    }

    public Fraction division(Fraction other) {
        int divNumerator = this.numerator * other.getDenominator();
        int divDenominator = this.denominator * other.getNumerator();
        System.out.printf("%d/%d / %d/%d = %d/%d * %d/%d = %d/%d\n", this.numerator, this.denominator, other.getNumerator(), other.getDenominator(), this.numerator, this.denominator, other.getDenominator(), other.getNumerator(), divNumerator, divDenominator);
        System.out.printf("\n");
        Fraction result = new Fraction(divNumerator, divDenominator);
        return result;
    }
}
