package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.retrofit2.SsResponse;
import java.util.Objects;
import javax.annotation.Nullable;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HttpException extends RuntimeException {
    private final int code;
    private final transient SsResponse<?> response;

    private static String getMessage(SsResponse<?> ssResponse) {
        checkNotNull(ssResponse, "response == null");
        return "HTTP " + ssResponse.code();
    }

    public HttpException(SsResponse<?> ssResponse) {
        super(getMessage(ssResponse));
        this.code = ssResponse.code();
        this.response = ssResponse;
    }

    public int code() {
        return this.code;
    }

    public SsResponse<?> response() {
        return this.response;
    }

    private static <T> T checkNotNull(@Nullable T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }
}
