package sample;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MessageTest {
  @Test
  void readsLibrary() {
    assertEquals("ok", Message.value());
  }
}
