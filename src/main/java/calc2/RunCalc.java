package calc2;


import calc2.exceptions.MathematicalOperatorNotFoundException;
import calc2.exceptions.MyRuntimeException;
import calc2.exceptions.OperandMismatchException;

import java.util.Scanner;

public class RunCalc {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println("""
                Калькулятор римских либо арабских чисел
                операнды должны соответствовать друг другу
                пример ввода
                XXX - XX
                30 - 60
                Для выхода набрать -1
                """);
        String newStr = "";

        String input = null;
        String operator = "";


//        CheckingTheInput checkingTheInput = new CheckingTheInput();

        while (true) {
            input = scanner.nextLine();
            if (input.equals("-1")) {
                System.out.println("Закончить вычисления");
                break;
            }
            boolean isMathOperationIsCorrect = false;
            String arabianOrRomanOperands = "";
            try {

                try {
                    isMathOperationIsCorrect = calculator.checkingTheInput.checkMathematicalOperation(input);
                    System.out.println("isMath " + isMathOperationIsCorrect);

                    arabianOrRomanOperands = calculator.checkingTheInput.match3(input);

                } catch (MathematicalOperatorNotFoundException | OperandMismatchException exx) {

                    if (exx instanceof MathematicalOperatorNotFoundException e) {
                        System.out.println("Внутреннее исключение отсутствие оператора");
                        throw new MathematicalOperatorNotFoundException("Отстствует оператор", e);
                    } else {
                        System.out.println("Внутреннее исключение об несоответствии операторов");
                        OperandMismatchException e = (OperandMismatchException) exx;
                        throw new OperandMismatchException("Некорректные операторы", e);
                    }
                }

                if (arabianOrRomanOperands.equals("roman")) {

                    calculator.initRomanNumbers(input);
                    System.out.println("Калькулятор римских цифр init " + Converter.arabicToRoman(calculator.getRes()));
                } else if (arabianOrRomanOperands.equals("arabian")) {

                    calculator.initArabicNumbers(input);
                    calculator.calculateAMathematicalExpression();
                    System.out.println("Калькулятор арабских цифр init " + calculator.getRes());
                } else {
                    System.out.println("Пустая строка");
                }
            } catch (RuntimeException ex) {
                System.out.println("Текст исключения: " + ex.getMessage());
                System.out.println("Причина исключения: " + ex.getCause());
                // System.out.println(ex.se);
                System.out.println("Ex");
                ex.printStackTrace();
                throw new RuntimeException("Exit: " + ex.getMessage());
            }
        }

    }
}
