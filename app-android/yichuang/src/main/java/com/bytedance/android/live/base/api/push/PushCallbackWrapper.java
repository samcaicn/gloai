package com.bytedance.android.live.base.api.push;

import com.bytedance.android.live.base.api.push.model.PushDataWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface PushCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.PushCallback";

    void onFailed(Throwable th);

    void onSuccess(PushDataWrapper pushDataWrapper);
}
