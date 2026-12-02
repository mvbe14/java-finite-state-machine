public class FiniteStateMachine {
    public enum State {
        S, ONE, TWO, THREE, F;

        @Override
        public String toString() {
            return switch (this) {
                case ONE -> "1";
                case TWO -> "2";
                case THREE -> "3";
                default -> name();
            };
        }
    }

    public State recognize(String input) {
        State state = State.S;
        for (char c : input.toCharArray()) {
            state = switch (state) {
                case S -> c == 'T' ? State.ONE : State.S;
                case ONE -> c == 'E' ? State.TWO : c == 'T' ? State.ONE : State.S;
                case TWO -> c == 'S' ? State.THREE : c == 'T' ? State.ONE : State.S;
                case THREE -> c == 'T' ? State.F : State.S;
                case F -> State.F;
            };
        }
        return state;
    }
}
