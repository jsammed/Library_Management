package com.example.library.Model.Filter;

import lombok.*;

@Getter
@NoArgsConstructor
public enum OperatorType {
    EQUALS("="),
    GREATER("<"),
    LESSER(">"),
    LIKE("like"),
    IN("in");

    private String value;

    OperatorType(String value){
        this.value = value;
    }
}
