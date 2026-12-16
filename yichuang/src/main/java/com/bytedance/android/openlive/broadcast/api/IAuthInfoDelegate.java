package com.bytedance.android.openlive.broadcast.api;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.android.openlive.broadcast.api.model.Token;

@MainThread
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IAuthInfoDelegate {

    @MainThread
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface IAuthCallback {
        void onFailed(int i, @Nullable String str);

        void onSuccess(@NonNull Token token);
    }

    void getAuthInfo(@NonNull IAuthCallback iAuthCallback);

    void updateAuthInfo(@NonNull IAuthCallback iAuthCallback);
}
