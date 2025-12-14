/**
 * Представлення відеокарти комп’ютера
 */
public class VideoCard implements ComputerPart {
    private int power;

    public VideoCard(int power) {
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

