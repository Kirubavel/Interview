package com.example.demo.Exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ErrorMsg {

    private int errorCode;
    private String errorMsg;

}
