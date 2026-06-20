package mars_rover;

// Fix: Primitive Obsession and Simulated Switch Statements
// By encapsulating direction state and behavior into an Enum, we remove the need for primitive strings ("N", "S") 
// and the long if/else chains that checked those strings to determine movement or rotation.
public enum Direction {
    N {
        @Override
        public Direction turnRight() { return E; }
        @Override
        public Direction turnLeft() { return W; }
        @Override
        public int moveY(int y, int displacement) { return y + displacement; }
        @Override
        public int moveX(int x, int displacement) { return x; }
    },
    S {
        @Override
        public Direction turnRight() { return W; }
        @Override
        public Direction turnLeft() { return E; }
        @Override
        public int moveY(int y, int displacement) { return y - displacement; }
        @Override
        public int moveX(int x, int displacement) { return x; }
    },
    E {
        @Override
        public Direction turnRight() { return S; }
        @Override
        public Direction turnLeft() { return N; }
        @Override
        public int moveY(int y, int displacement) { return y; }
        @Override
        public int moveX(int x, int displacement) { return x + displacement; }
    },
    W {
        @Override
        public Direction turnRight() { return N; }
        @Override
        public Direction turnLeft() { return S; }
        @Override
        public int moveY(int y, int displacement) { return y; }
        @Override
        public int moveX(int x, int displacement) { return x - displacement; }
    };

    public abstract Direction turnRight();
    public abstract Direction turnLeft();
    public abstract int moveY(int y, int displacement);
    public abstract int moveX(int x, int displacement);
}
