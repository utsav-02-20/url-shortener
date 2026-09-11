package com.utsav.urlshortener.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Base62EncoderTest {

    private Base62Encoder base62Encoder;

    @BeforeEach
    void setUp() {
        base62Encoder = new Base62Encoder();
    }

    @Test
    void testEncodeAndDecodeZero() {
        String encoded = base62Encoder.encode(0);
        assertNotNull(encoded);
        assertEquals("a", encoded);

        long decoded = base62Encoder.decode(encoded);
        assertEquals(0, decoded);
    }

    @Test
    void testEncodeAndDecodePositiveNumbers() {
        long originalId = 123456789L;
        String encoded = base62Encoder.encode(originalId);
        assertNotNull(encoded);
        assertFalse(encoded.isEmpty());

        long decoded = base62Encoder.decode(encoded);
        assertEquals(originalId, decoded);
    }

    @Test
    void testConsistency() {
        long id = 99999L;
        String encoded1 = base62Encoder.encode(id);
        String encoded2 = base62Encoder.encode(id);
        assertEquals(encoded1, encoded2);
    }
}
