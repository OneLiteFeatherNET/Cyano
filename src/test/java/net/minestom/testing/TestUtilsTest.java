package net.minestom.testing;

import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TestUtilsTest {

    @Test
    void assertPointAcceptsSamePosition() {
        assertDoesNotThrow(() -> TestUtils.assertPoint(new Vec(1, 2, 3), new Pos(1, 2, 3, 90f, 45f)));
    }

    @Test
    void assertPointRejectsDifferentPosition() {
        assertThrows(AssertionFailedError.class, () -> TestUtils.assertPoint(Vec.ZERO, new Vec(0, 1, 0)));
    }
}
