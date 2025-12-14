/**
 * Представлення оперативної пам’ятті комп’ютера
 */
public class Memory implements ComputerPart {
    private int power;

    public Memory(int power) {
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
