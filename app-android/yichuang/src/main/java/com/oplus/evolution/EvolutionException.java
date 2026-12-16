package com.oplus.evolution;

import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class EvolutionException extends Exception {
    public static final int CODE_ERROR_CONNECT_ALREADY = 3;
    public static final int CODE_ERROR_INVALID_PARAS = 2;
    public static final int CODE_ERROR_NONE = -1;
    public static final int CODE_ERROR_NO_PERMISSION = 1;
    public static final int CODE_ERROR_SATELLITE_UNAVAILABLE = 4;
    public static final int CODE_ERROR_UNSPECIFIED = 0;
    private int mCode;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteErrorCode {
    }

    public EvolutionException(String message) {
        super(getMessage(message, 0));
        this.mCode = 0;
    }

    public EvolutionException(String message, int code) {
        super(getMessage(message, code));
        this.mCode = 0;
        this.mCode = code;
    }

    public int getCode() {
        return this.mCode;
    }

    private static String getMessage(String message, int code) {
        if (!TextUtils.isEmpty(message)) {
            return message + " (code: " + code + ")";
        }
        return "code: " + code;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "evoExept: " + getCode() + ", " + getMessage();
    }
}
