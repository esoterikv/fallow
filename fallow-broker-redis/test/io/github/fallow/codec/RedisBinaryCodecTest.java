package io.github.fallow.codec;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class RedisBinaryCodecTest {

    private final RedisBinaryCodec codec = RedisBinaryCodec.INSTANCE;

    @Test
    void decodesKeyEncodedWithEncodeKey() {
        String key = "broadcast:topic";

        String decoded = codec.decodeKey(codec.encodeKey(key));

        assertEquals(key, decoded);
    }

    @Test
    void decodesValueEncodedWithEncodeValue() {
        byte[] value = "payload".getBytes(StandardCharsets.UTF_8);

        byte[] decoded = codec.decodeValue(codec.encodeValue(value));

        assertArrayEquals(value, decoded);
    }

    @Test
    void decodesEmptyKeyAndValue() {
        assertEquals("", codec.decodeKey(codec.encodeKey("")));
        assertArrayEquals(new byte[0], codec.decodeValue(codec.encodeValue(new byte[0])));
    }

    @Test
    void decodeKeyDoesNotConsumeMoreThanAvailable() {
        ByteBuffer buffer = StandardCharsets.UTF_8.encode("hello");

        String decoded = codec.decodeKey(buffer);

        assertEquals("hello", decoded);
        assertEquals(0, buffer.remaining());
    }
}
