package io.github.mabals.pocketrand.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SensitiveDataTest {

    @Test
    void masksLongNumbersButKeepsShortOnes() {
        assertEquals("TRANSFER TO [number removed] REF 1234",
                SensitiveData.mask("TRANSFER TO 1234567890 REF 1234"));
    }
}