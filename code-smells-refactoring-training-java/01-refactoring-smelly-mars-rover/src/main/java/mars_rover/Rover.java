package mars_rover;

public class Rover {

    // Fix: Primitive Obsession
    // Switched from primitive 'String direction' to the robust 'Direction' enum
    private Direction direction;
    private int y;
    private int x;

    public Rover(int x, int y, String direction) {
        // Keep accepting String to maintain backwards compatibility with existing tests
        this.direction = Direction.valueOf(direction);
        this.y = y;
        this.x = x;
    }

    // Fix: Long Method
    // The original method was 52 lines long doing everything.
    // We split it into smaller, distinct methods: receive, executeCommand, turn, and move.
    public void receive(String commandsSequence) {
        for (int i = 0; i < commandsSequence.length(); ++i) {
            String command = commandsSequence.substring(i, i + 1);
            executeCommand(command);
        }
    }

    private void executeCommand(String command) {
        if (command.equals("l") || command.equals("r")) {
            turn(command);
        } else {
            move(command);
        }
    }

    private void turn(String command) {
        // Fix: Simulated Switch (If-Else Chain)
        // Delegated the rotation responsibility to the Direction enum instead of long if-else blocks.
        if (command.equals("r")) {
            direction = direction.turnRight();
        } else {
            direction = direction.turnLeft();
        }
    }

    private void move(String command) {
        // Fix: Simulated Switch (If-Else Chain)
        // Delegated coordinate update logic to the Direction enum.
        int displacement = command.equals("f") ? 1 : -1;
        x = direction.moveX(x, displacement);
        y = direction.moveY(y, displacement);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Rover rover = (Rover) o;

        if (y != rover.y) return false;
        if (x != rover.x) return false;
        return direction == rover.direction;
    }

    @Override
    public int hashCode() {
        int result = direction != null ? direction.hashCode() : 0;
        result = 31 * result + y;
        result = 31 * result + x;
        return result;
    }

    @Override
    public String toString() {
        return "Rover{" +
            "direction='" + direction + '\'' +
            ", y=" + y +
            ", x=" + x +
            '}';
    }
}
