package assignmentarrayTDD;

public class Fraction {
    private int[] numbers;


    public Fraction(int number1, int number2) {
        numbers = new int[2];
        numbers[0] = number1;
        numbers[1] = number2;

    }


    public int getNumerator() {
        return numbers[0];
    }

    public int getDenominator() {
        return numbers[1];
    }


    public String checkDenominator() {
        String result = numbers[0] + "/" + numbers[1];
        if (numbers[1] == 0) {

            result = "Error";
        }

        return result;
    }


}

