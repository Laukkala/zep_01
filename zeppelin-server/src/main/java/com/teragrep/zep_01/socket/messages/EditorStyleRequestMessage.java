package com.teragrep.zep_01.socket.messages;

import com.teragrep.zep_01.common.Jsonable;
import jakarta.json.JsonException;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class EditorStyleRequestMessage implements Jsonable {
    private final JsonObject json;

    public EditorStyleRequestMessage(final JsonObject msgAsJson) {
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

    public int fontSize() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("fontSize") || !data.get("fontSize").getValueType().equals(JsonValue.ValueType.NUMBER)) {
                throw new JsonException("Json does not contain a fontSize field!");
            } else {
                return data.getInt("fontSize");
            }
        }
    }

    public String editorMode() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("editorMode") || !data.get("editorMode").getValueType().equals(JsonValue.ValueType.STRING)) {
                throw new JsonException("Json does not contain a editorMode field!");
            } else {
                return data.getString("editorMode");
            }
        }
    }


    public int colWidth() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("colWidth") || !data.get("colWidth").getValueType().equals(JsonValue.ValueType.NUMBER)) {
                throw new JsonException("Json does not contain a colWidth field!");
            } else {
                return data.getInt("colWidth");
            }
        }
    }

    public boolean lineNumberVisibility() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("lineNumberVisibility") || !(data.get("lineNumberVisibility").getValueType().equals(JsonValue.ValueType.FALSE) || data.get("lineNumberVisibility").getValueType().equals(JsonValue.ValueType.TRUE))) {
                throw new JsonException("Json does not contain lineNumberVisibility!");
            } else {
                return data.getBoolean("lineNumberVisibility");
            }
        }
    }

    public boolean enabled() throws JsonException {
        if(!json.containsKey("data") || !json.get("data").getValueType().equals(JsonValue.ValueType.OBJECT)) {
            throw new JsonException("Json does not contain a data object!");
        }
        else {
            final JsonObject data = json.getJsonObject("data");
            if (!data.containsKey("enabled") || !(data.get("enabled").getValueType().equals(JsonValue.ValueType.FALSE) || data.get("enabled").getValueType().equals(JsonValue.ValueType.TRUE))) {
                throw new JsonException("Json does not contain a enabled field!");
            } else {
                return data.getBoolean("enabled");
            }
        }
    }

    public Map<String, Object> asMap(){
        final Map<String, Object> configMap = new HashMap<>();
        try{
            boolean lineNumberVisibility = lineNumberVisibility();
            configMap.put("lineNumbers",lineNumberVisibility);
        } catch (JsonException jsonException){
            // key omitted
        }

        try{
            int fontSize = fontSize();
            configMap.put("fontSize",fontSize);
        } catch (JsonException jsonException){
            // key omitted
        }

        try{
            int colWidth = colWidth();
            configMap.put("colWidth",colWidth);
        } catch (JsonException jsonException){
            // key omitted
        }

        try{
            String editorMode = editorMode();
            configMap.put("editorMode",editorMode);
        } catch (JsonException jsonException){
            // key omitted
        }

        try{
            boolean enabled = enabled();
            configMap.put("enabled",enabled);
        } catch (JsonException jsonException){
            // key omitted
        }
        return configMap;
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
            final EditorStyleRequestMessage that = (EditorStyleRequestMessage) o;
            equals = Objects.equals(json, that.json);
        }
        return equals;
    }

    @Override
    public int hashCode() {
        return Objects.hash(json);
    }
}
