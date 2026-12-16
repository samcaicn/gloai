package com.oplus.wrapper.policy;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class GestureNavigationSettingsObserver {
    private final com.android.internal.policy.GestureNavigationSettingsObserver mTarget;

    @Deprecated
    public GestureNavigationSettingsObserver(Handler handler, Context context, Runnable onChangeRunnable) {
        this.mTarget = new com.android.internal.policy.GestureNavigationSettingsObserver(handler, (Handler) null, context, onChangeRunnable);
    }

    public GestureNavigationSettingsObserver(Handler mainHandler, Handler bgHandler, Context context, Runnable onChangeRunnable) {
        this.mTarget = new com.android.internal.policy.GestureNavigationSettingsObserver(mainHandler, bgHandler, context, onChangeRunnable);
    }

    public void registerForCallingUser() {
        this.mTarget.registerForCallingUser();
    }

    public void unregister() {
        this.mTarget.unregister();
    }

    public int getLeftSensitivityForCallingUser(Resources userRes) {
        return this.mTarget.getLeftSensitivityForCallingUser(userRes);
    }

    public int getRightSensitivityForCallingUser(Resources userRes) {
        return this.mTarget.getLeftSensitivityForCallingUser(userRes);
    }
}
