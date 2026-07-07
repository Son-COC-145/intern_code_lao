package com.lao.core.exception.domain;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
public class EphrException extends RuntimeException {
    private final String i18nKey;
    private final int code;

    public EphrException(String i18nKey, int code) {
        super("Validation for code " + code);
        this.i18nKey = i18nKey;
        this.code = code;
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }
}
