package com.teragrep.zep_01.socket.messages;

import jakarta.json.Json;
import jakarta.json.JsonException;
import jakarta.json.JsonObject;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

final class EditorStyleRequestMessageTest {

    @Test
    public void configurationValuesTest(){
        // Given JsonObject contains all fields.
        final String paragraphId = "paragraphId";
        final int fontSize = 8;
        final boolean lineNumberVisibility = true;
        final String editorMode = "report";
        final boolean enabled = false;
        final JsonObject messageJson = Json.createObjectBuilder()
                .add("data", Json.createObjectBuilder()
                        .add("paragraphId",paragraphId)
                        .add("enabled",enabled)
                        .add("lineNumberVisibility",lineNumberVisibility)
                        .add("fontSize",fontSize)
                        .add("editorMode",editorMode))
                .build();
        final EditorStyleRequestMessage message = new EditorStyleRequestMessage(messageJson);
        Assertions.assertEquals(paragraphId,message.paragraphId());
        Assertions.assertEquals(4,message.asMap().size());
        Assertions.assertEquals(fontSize,message.fontSize());
        Assertions.assertEquals(fontSize,message.asMap().get("fontSize"));
        Assertions.assertEquals(lineNumberVisibility,message.lineNumberVisibility());
        Assertions.assertEquals(lineNumberVisibility,message.asMap().get("lineNumbers"));
        Assertions.assertEquals(enabled,message.enabled());
        Assertions.assertEquals(enabled,message.asMap().get("enabled"));
        Assertions.assertEquals(editorMode,message.editorMode());
        Assertions.assertEquals(editorMode,message.asMap().get("editorMode"));
    }

    @Test
    public void invalidRequestMessageTest(){

        // Given JsonObject does not contain any of the required fields.
        final JsonObject messageJson = Json.createObjectBuilder()
                .build();
        final EditorStyleRequestMessage message = new EditorStyleRequestMessage(messageJson);
        // Should throw an error when trying to retrieve any of the parameters
        Assertions.assertThrows(JsonException.class,()-> message.paragraphId());
    }


    @Test
    public void omittedConfigurationValuesTest(){

        // Given JsonObject does not contain any of the required fields.
        final String paragraphId = "paragraphId";
        final JsonObject messageJson = Json.createObjectBuilder()
                .add("data", Json.createObjectBuilder()
                        .add("paragraphId",paragraphId))
                .build();
        final EditorStyleRequestMessage message = new EditorStyleRequestMessage(messageJson);
        Assertions.assertEquals(paragraphId,message.paragraphId());
        // if all configuration values are omitted, should return an empty map
        Assertions.assertTrue(message.asMap().isEmpty());
    }

    @Test
    public void partialConfigurationValuesTest(){

        // Given JsonObject contains only some fields.
        final String paragraphId = "paragraphId";
        final int fontSize = 8;
        final JsonObject messageJson = Json.createObjectBuilder()
                .add("data", Json.createObjectBuilder()
                        .add("paragraphId",paragraphId)
                        .add("fontSize",fontSize))
                .build();
        final EditorStyleRequestMessage message = new EditorStyleRequestMessage(messageJson);
        // if all some values are omitted, should return existing keys only
        Assertions.assertEquals(1,message.asMap().size());
        Assertions.assertEquals(fontSize,message.fontSize());
        Assertions.assertEquals(fontSize,message.asMap().get("fontSize"));
    }

    @Test
    public void malformedConfigurationValuesTest(){
        // Given JsonObject contains malformed fields.
        final String paragraphId = "paragraphId";
        final String fontSize = "8";
        final int lineNumberVisibility = 1;
        final String enabled = "true";
        final JsonObject messageJson = Json.createObjectBuilder()
                .add("data", Json.createObjectBuilder()
                        .add("paragraphId",paragraphId)
                        .add("enabled",enabled)
                        .add("lineNumberVisibility",lineNumberVisibility)
                        .add("fontSize",fontSize))
                .build();
        final EditorStyleRequestMessage message = new EditorStyleRequestMessage(messageJson);
        // map representation should omit misconfigured fields
        Assertions.assertEquals(paragraphId,message.paragraphId());
        Assertions.assertEquals(0,message.asMap().size());
        // accessing misconfigured fields should throw an Exception
        Assertions.assertThrows(JsonException.class, message::fontSize);
        Assertions.assertThrows(JsonException.class, message::lineNumberVisibility);
        Assertions.assertThrows(JsonException.class, message::enabled);
    }

    @Test
    void equalsVerifier() {
        EqualsVerifier.forClass(EditorStyleRequestMessage.class).verify();
    }
}