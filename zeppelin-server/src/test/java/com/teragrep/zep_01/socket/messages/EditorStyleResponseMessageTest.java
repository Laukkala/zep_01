package com.teragrep.zep_01.socket.messages;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

final class EditorStyleResponseMessageTest {

    @Test
    void asJsonTest() {
        final String noteId = "testNote";
        final String paragraphId = "testParagraph";

        Map<String, Object> configMap = new HashMap<>();
        configMap.put("enabled",true);
        configMap.put("lineNumberVisibility",true);
        configMap.put("fontSize",8);

        final JsonObject configAsJson = Json.createObjectBuilder(configMap).build();
        final JsonObject expectedJson = Json.createObjectBuilder()
                .add("noteId",noteId)
                .add("paragraphId",paragraphId)
                .add("config",configAsJson)
                .build();

        final EditorStyleResponseMessage testMessage = new EditorStyleResponseMessage(noteId,paragraphId,configMap);
        final JsonObject actualJson = testMessage.asJson();
        Assertions.assertEquals(expectedJson,actualJson);
    }

    @Test
    void equalsVerifier() {
        EqualsVerifier.forClass(EditorStyleResponseMessage.class).verify();
    }
}