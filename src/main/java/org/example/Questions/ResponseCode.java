package org.example.Questions;

import net.serenitybdd.screenplay.Question;

public final class ResponseCode {
    private ResponseCode() {}
    public static Question<String> alertMessage() {
        return actor -> actor.recall("lastAlert");
    }

}
