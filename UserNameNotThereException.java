package com.example.demo.Exception;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserNameNotThereException extends RuntimeException{

    private String msg;

    public UserNameNotThereException(String msg){
        super(msg);
        this.msg = msg;
    }
}
