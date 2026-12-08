package com.teragrep.zep_01.socket.messages;

import com.teragrep.zep_01.common.Jsonable;
import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.util.Map;
import java.util.Objects;

public final class EditorStyleResponseMessage implements Jsonable {

    private final String noteId;
    private final String paragraphId;
    private final Map<String, Object> config;

    public EditorStyleResponseMessage(final String noteId, final String paragraphId, final Map<String, Object> config){
        this.noteId = noteId;
        this.paragraphId = paragraphId;
        this.config = config;
    }

    @Override
    public JsonObject asJson() {
        if(!(config.get("fontSize") instanceof Integer)){
            throw new RuntimeException("Malformed data within Config, expected fontSize to be integer!");
        };
        if(!(config.get("lineNumberVisibility") instanceof Boolean)){
            throw new RuntimeException("Malformed data within Config, expected lineNumberVisibility to be boolean!");
        };
        final JsonObject configAsJson = Json.createObjectBuilder()
                .add("lineNumberVisibility", (boolean) config.get("lineNumberVisibility"))
                .add("fontSize", (int) config.get("fontSize"))
                .build();
        final JsonObject messageData = Json.createObjectBuilder()
                .add("noteId",noteId)
                .add("paragraphId",paragraphId)
                .add("data", configAsJson)
                .build();
        return messageData;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EditorStyleResponseMessage that = (EditorStyleResponseMessage) o;
        return Objects.equals(noteId, that.noteId) && Objects.equals(paragraphId, that.paragraphId) && Objects.equals(config, that.config);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noteId, paragraphId, config);
    }
}
