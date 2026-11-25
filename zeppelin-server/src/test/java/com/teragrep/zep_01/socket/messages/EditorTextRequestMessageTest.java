package com.teragrep.zep_01.socket.messages;

import jakarta.json.Json;
import jakarta.json.JsonException;
import jakarta.json.JsonObject;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EditorTextRequestMessageTest {

    @Test
    public void invalidRequestMessageTest(){

        // Given JsonObject does not contain any of the required fields.
        final JsonObject messageJson = Json.createObjectBuilder()
                .build();
        final EditorTextRequestMessage message = new EditorTextRequestMessage(messageJson);
        // Should throw an error when trying to retrieve any of the parameters
        Assertions.assertThrows(JsonException.class,()-> message.paragraphId());
        Assertions.assertThrows(JsonException.class,()-> message.text());
    }
    @Test
    void equalsVerifier() {
        EqualsVerifier.forClass(EditorTextRequestMessage.class).verify();
    }
}