/**
 * Клас-обробник, який виконує виведення інформації
 */
public class DisplayVisitor implements ComputerPartVisitor {

    @Override
    public void visit(Processor processor) {
        System.out.println("Processor, power = " + processor.getPower());
    }

    @Override
    public void visit(Memory memory) {
        System.out.println("Memory, power = " + memory.getPower());
    }

    @Override
    public void visit(VideoCard videoCard) {
        System.out.println("VideoCard, power = " + videoCard.getPower());
    }

    @Override
    public void visit(Computer computer) {
        System.out.println("Computer:");
    }
}

