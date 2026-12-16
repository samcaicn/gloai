package com.bytedance.retrofit2;

import com.bytedance.retrofit2.client.Request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    Call<T> clone();

    void enqueue(Callback<T> callback);

    SsResponse<T> execute() throws Exception;

    boolean isCanceled();

    boolean isExecuted();

    Request request();
}
