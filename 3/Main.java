interface IOperation {
    String getSign();
    String getName();
    int estimate(int a, int b);
}

class Addition implements IOperation {
    public String getSign() {
        return "+";
    }

    public String getName() {
        return "Сложение";
    }

    public int estimate(int a, int b) {
        return a + b;
    }
}

class Subtraction implements IOperation {
    public String getSign() {
        return "-";
    }

    public String getName() {
        return "Вычитание";
    }

    public int estimate(int a, int b) {
        return a - b;
    }
}

class Multiplication implements IOperation {
    public String getSign() {
        return "*";
    }

    public String getName() {
        return "Умножение";
    }

    public int estimate(int a, int b) {
        return a * b;
    }
}

class Maximum implements IOperation {
    public String getSign() {
        return "MAX";
    }

    public String getName() {
        return "Максимум";
    }

    public int estimate(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }
}

public class Main {
    public static void main(String[] args) {
        IOperation[] operations = {
            new Addition(),
            new Subtraction(),
            new Multiplication(),
            new Maximum()
        };

        int a = 120;
        int b = 24;

        for (int i = 0; i < operations.length; i++) {
            IOperation op = operations[i];
            System.out.println(op.getName());
            System.out.println(a + " " + op.getSign() + " " + b + " = " + op.estimate(a, b));
        }
    }
}
