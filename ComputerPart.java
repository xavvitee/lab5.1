/**
 * Визначає спільну поведінку всіх компонентів комп’ютера та підтримує механізм прийому обробника для виконання операцій.
 */
public interface ComputerPart {
    void accept(ComputerPartVisitor visitor);
}

