package creational.singleton.logger;

import creational.singleton.ConnectionPoolEnum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConnectionPoolEnumTest {

    @Test
    void shouldReturnSameInstance() {

        ConnectionPoolEnum instance1 = ConnectionPoolEnum.INSTANCE;
        ConnectionPoolEnum instance2 = ConnectionPoolEnum.INSTANCE;

        assertSame(instance1, instance2);
    }

    @Test
    void shouldHaveOnlyOneEnumInstance() {

        ConnectionPoolEnum[] instances = ConnectionPoolEnum.values();

        assertEquals(1, instances.length);
    }
}