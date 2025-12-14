/**
 * Вивід інформації
 */
public class Main {
    public static void main(String[] args) {

        Computer computer = new Computer();
        computer.addPart(new Processor(95));
        computer.addPart(new Memory(30));
        computer.addPart(new VideoCard(150));

        // Обчислення потужності
        PowerCalculatorVisitor powerVisitor = new PowerCalculatorVisitor();
        computer.accept(powerVisitor);
        System.out.println("Total power: " + powerVisitor.getTotalPower() + " W");

        // Виведення структури
        DisplayVisitor displayVisitor = new DisplayVisitor();
        computer.accept(displayVisitor);
    }
}
