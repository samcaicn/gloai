package com.bytedance.android.openlive.broadcast.api;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.android.openlive.broadcast.api.model.AccountInfoResp;
import com.bytedance.android.openlive.broadcast.api.model.Token;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IBroadcastAuth {
    public static final int USER_UNAUTHORIZED = 4019002;

    @Nullable
    Token getAccessToken();

    @Nullable
    @WorkerThread
    AccountInfoResp getAccountInfo();

    boolean isAuthorized();

    @MainThread
    void login(@NonNull Activity activity, @NonNull AccountAuthCallback accountAuthCallback);

    @MainThread
    void login(@NonNull Activity activity, boolean z, boolean z2, @NonNull AccountAuthCallback accountAuthCallback);

    @MainThread
    void login(@NonNull Activity activity, boolean z, boolean z2, boolean z3, @NonNull AccountAuthCallback accountAuthCallback);

    void quitLogin();

    void refreshToken(@NonNull AccountAuthCallback accountAuthCallback);
}
