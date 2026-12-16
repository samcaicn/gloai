package com.bytedance.android.livesdkapi;

import android.app.Activity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ICaptchaExceptionChecker {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Listener {
        void notCaptchaException();

        void onCancel();

        void onFailed();

        void onSuccess();
    }

    void handleCaptcha(Activity activity, Exception exc, String str, String str2, Listener listener);

    boolean isCaptchaException(Exception exc);
}
