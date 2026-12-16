package com.android.ttcjpaysdk.base.service;

import kotlin.Metadata;

/* compiled from: IFingerprintGuideCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/android/ttcjpaysdk/base/service/IFingerprintGuideCallback;", "", "onAuthErrorEvent", "", "onAuthFailedEvent", "onAuthSucceededEvent", "onEnableFailedEvent", "onEnableSucceededEvent", "onFingerprintDialogCancelClickEvent", "onFingerprintDialogImpEvent", "onHandleVerifyFingerprintErrorEvent", "base-service_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IFingerprintGuideCallback {
    void onAuthErrorEvent();

    void onAuthFailedEvent();

    void onAuthSucceededEvent();

    void onEnableFailedEvent();

    void onEnableSucceededEvent();

    void onFingerprintDialogCancelClickEvent();

    void onFingerprintDialogImpEvent();

    void onHandleVerifyFingerprintErrorEvent();
}
