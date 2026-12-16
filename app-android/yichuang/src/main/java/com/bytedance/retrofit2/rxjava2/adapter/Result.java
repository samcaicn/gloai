package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.retrofit2.SsResponse;
import java.util.Objects;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Result<T> {

    @Nullable
    private final Throwable error;

    @Nullable
    private final SsResponse<T> response;

    public static <T> Result<T> error(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new Result<>(null, th);
    }

    public static <T> Result<T> response(SsResponse<T> ssResponse) {
        Objects.requireNonNull(ssResponse, "response == null");
        return new Result<>(ssResponse, null);
    }

    private Result(@Nullable SsResponse<T> ssResponse, @Nullable Throwable th) {
        this.response = ssResponse;
        this.error = th;
    }

    @Nullable
    public SsResponse<T> response() {
        return this.response;
    }

    @Nullable
    public Throwable error() {
        return this.error;
    }

    public boolean isError() {
        return this.error != null;
    }
}
