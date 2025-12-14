/**
 * Представлення центрального процесору комп’ютера
 */
public class Processor implements ComputerPart {
    private int power;

    public Processor(int power) {
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    @Override
    public void accept(ComputerPartVisitor visitor) {
        visitor.visit(this);
    }
}

