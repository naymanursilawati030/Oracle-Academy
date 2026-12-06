public int num = 10;

int getFactorial() {
    int factorial = 1;
    for (int i = num; i > 0; i--) {
        factorial *= i;
    }
    return factorial;
}

public String toString() {
    String s = "Factorial: " + num + "! = ";
    for (int i = 1; i <= num; i++) {
        s += i;
        if (i < num) s += " * ";
    }
    return s + " = " + getFactorial();
}