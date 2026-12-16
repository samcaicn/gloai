package com.bytedance.retrofit2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ExpandCallback<T> extends Callback<T> {
    void onAsyncPreRequest(RequestBuilder requestBuilder);

    void onAsyncResponse(Call<T> call, SsResponse<T> ssResponse);
}
