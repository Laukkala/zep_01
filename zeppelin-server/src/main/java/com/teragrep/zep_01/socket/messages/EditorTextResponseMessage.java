package com.teragrep.zep_01.socket.messages;

import com.teragrep.zep_01.common.Jsonable;
import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.util.Objects;

public final class EditorTextResponseMessage implements Jsonable {

    private final String noteId;
    private final String paragraphId;
    private final String text;

    public EditorTextResponseMessage(final String noteId, final String paragraphId, final String text){
        this.noteId = noteId;
        this.paragraphId = paragraphId;
        this.text = text;
    }

    @Override
    public JsonObject asJson() {
        final JsonObject messageData = Json.createObjectBuilder()
                .add("noteId",noteId)
                .add("paragraphId",paragraphId)
                .add("text",text)
                .build();
        return messageData;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EditorTextResponseMessage that = (EditorTextResponseMessage) o;
        return Objects.equals(noteId, that.noteId) && Objects.equals(paragraphId, that.paragraphId) && Objects.equals(text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noteId, paragraphId, text);
    }
}
