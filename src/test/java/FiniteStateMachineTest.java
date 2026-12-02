import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class FiniteStateMachineTest {
    @ParameterizedTest
    @CsvSource({"'',S", "abc,S", "T,1", "TE,2", "TES,3", "abcTES,3", "TEST,F", "abcTESTabc,F", "TTEST,F", "TETEST,F", "TTTEST,F", "TEA,S", "TEX,S", "TESX,S", "test,S", "TESTTEST,F", "TT,1", "TET,1"})
    void states(String input, String expected) {
        assertEquals(expected, new FiniteStateMachine().recognize(input).toString());
    }
}
