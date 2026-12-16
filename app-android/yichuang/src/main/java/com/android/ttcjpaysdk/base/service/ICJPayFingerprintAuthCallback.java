package com.android.ttcjpaysdk.base.service;

import javax.crypto.Cipher;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFingerprintAuthCallback {
    void onAuthError();

    void onAuthFailed();

    void onAuthSucceeded(Cipher cipher);
}
