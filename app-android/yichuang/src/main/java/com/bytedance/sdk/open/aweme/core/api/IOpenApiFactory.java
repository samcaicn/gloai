package com.bytedance.sdk.open.aweme.core.api;

import android.content.Context;
import com.bytedance.sdk.open.aweme.core.api.IOpenApi;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IOpenApiFactory<T extends IOpenApi> {
    Class<T> apiClass();

    T createApi(Context context);
}
