package com.teragrep.zep_01.socket.messages;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EditorTextResponseMessageTest {

    @Test
    void asJsonTest() {
        final String noteId = "testNote";
        final String paragraphId = "testParagraph";
        final String testText = "testText";

        final JsonObject expectedJson = Json.createObjectBuilder()
                .add("noteId",noteId)
                .add("paragraphId",paragraphId)
                .add("text",testText)
                .build();

        final EditorTextResponseMessage testMessage = new EditorTextResponseMessage(noteId,paragraphId,testText);
        final JsonObject actualJson = testMessage.asJson();
        Assertions.assertEquals(expectedJson,actualJson);
    }

    @Test
    void equalsVerifier() {
        EqualsVerifier.forClass(EditorTextResponseMessage.class).verify();
    }
}