package net.minestom.testing;

import net.minestom.server.property.ServerProperties;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EnvironmentTest {

    @Test
    void insideTest() {
        assertTrue(ServerProperties.INSIDE_TEST.get());
    }
}
