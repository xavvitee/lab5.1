/**
 * Інтерфейс обробника, який оголошує узгоджений набір методів
 * для виконання операцій над різними типами компонентів комп’ютера.
 */
public interface ComputerPartVisitor {
    void visit(Processor processor);
    void visit(Memory memory);
    void visit(VideoCard videoCard);
    void visit(Computer computer);
}

