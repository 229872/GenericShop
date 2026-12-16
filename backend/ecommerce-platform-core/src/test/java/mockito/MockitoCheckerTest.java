package mockito;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.mock;

class MockitoCheckerTest {

    @Test
    void should_run_mockito_as_java_agent() {
        List result = mock(List.class);
    }
}
