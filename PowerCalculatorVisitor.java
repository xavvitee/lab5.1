/**
 * Клас-обробник, призначений для обчислення загальної потужності
 */
public class PowerCalculatorVisitor implements ComputerPartVisitor {

    private int totalPower = 0;

    public int getTotalPower() {
        return totalPower;
    }

    @Override
    public void visit(Processor processor) {
        totalPower += processor.getPower();
    }

    @Override
    public void visit(Memory memory) {
        totalPower += memory.getPower();
    }

    @Override
    public void visit(VideoCard videoCard) {
        totalPower += videoCard.getPower();
    }

    @Override
    public void visit(Computer computer) {
        // Computer не споживає потужність напряму
    }
}

