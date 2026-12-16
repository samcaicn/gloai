package com.android.internal.policy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IDecorViewWrapper {
    default IDecorViewExt getExtImpl() {
        return new IDecorViewExt() { // from class: com.android.internal.policy.IDecorViewWrapper.1
        };
    }

    default PhoneWindow getWindow() {
        return null;
    }
}
