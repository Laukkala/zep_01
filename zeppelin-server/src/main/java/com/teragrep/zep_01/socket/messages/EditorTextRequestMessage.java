package com.teragrep.zep_01.socket.messages;

import com.teragrep.zep_01.common.Jsonable;
import jakarta.json.JsonException;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

import java.util.Objects;

public final class EditorTextRequestMessage implements Jsonable {
    private final JsonObject json;

    public EditorTextRequestMessage(final JsonObject msgAsJson) {
        this.json = msgAsJson;
    }

    public String paragraphId() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("paragraphId") || !data.get("paragraphId").getValueType().equals(JsonValue.ValueType.STRING)) {
                throw new JsonException("Json does not contain a paragraphId!");
            } else {
                return data.getString("paragraphId");
            }
        }
    }

    public String text() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("text") || !data.get("text").getValueType().equals(JsonValue.ValueType.STRING)) {
                throw new JsonException("Json does not contain a text field!");
            } else {
                return data.getString("text");
            }
        }
    }

    @Override
    public JsonValue asJson() {
        return json;
    }

    @Override
    public boolean equals(final Object o) {
        final boolean equals;
        if (this == o) {
            equals = true;
        } else if (o == null || getClass() != o.getClass()) {
            equals = false;
        } else {
            final EditorTextRequestMessage that = (EditorTextRequestMessage) o;
            equals = Objects.equals(json, that.json);
        }
        return equals;
    }

    @Override
    public int hashCode() {
        return Objects.hash(json);
    }
}
