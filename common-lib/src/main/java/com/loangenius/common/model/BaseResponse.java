package com.loangenius.common.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BaseResponse<T> {
    private final boolean success;
    private final T data;
    private final String message;
}
