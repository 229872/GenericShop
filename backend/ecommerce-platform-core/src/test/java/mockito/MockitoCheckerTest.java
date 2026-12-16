package mockito;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import pl.bdygasinski.ecommerceplatform.testcore.IntegrationTests;
import pl.bdygasinski.ecommerceplatform.testcore.UnitTests;

import java.util.List;

import static org.mockito.Mockito.mock;

@IntegrationTests
class MockitoCheckerTest {

    @Test
    void should_run_mockito_as_java_agent() {
        List result = mock(List.class);
    }
}
