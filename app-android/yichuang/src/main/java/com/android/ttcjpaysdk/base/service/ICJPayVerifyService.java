package com.android.ttcjpaysdk.base.service;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyService extends ICJPayService {
    String getCheckList();

    void initVerifyComponents(Context context, int i, ICJPayVerifyParamsCallBack iCJPayVerifyParamsCallBack, ICJPayVerifyResultCallBack iCJPayVerifyResultCallBack, ICJPayVerifyCardSignCallBack iCJPayVerifyCardSignCallBack, ICJPayVerifyFingerprintCallBack iCJPayVerifyFingerprintCallBack, ICJPayVerifyOneStepPaymentCallBack iCJPayVerifyOneStepPaymentCallBack);

    boolean isLocalEnableFingerprint(Context context, String str, boolean z);

    boolean isRelease();

    boolean onBackPressed();

    void release();

    void setPayMethod(String str);

    void start(int i, int i2, int i3, boolean z);

    void stop();
}
