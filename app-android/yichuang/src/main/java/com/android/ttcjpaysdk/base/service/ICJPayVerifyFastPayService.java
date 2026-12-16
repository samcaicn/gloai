package com.android.ttcjpaysdk.base.service;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyFastPayService extends ICJPayService {
    String getCheckList();

    boolean hasShownKeepDialog();

    void initVerifyComponents(Context context, int i, ICJPayVerifyFastPayParamsCallBack iCJPayVerifyFastPayParamsCallBack, ICJPayVerifyFastPayResultCallBack iCJPayVerifyFastPayResultCallBack);

    boolean isEmpty();

    boolean onBackPressed();

    void release();

    void setHashShownKeepDialog();

    void setPayMethod(String str);

    void start(String str, int i, int i2, boolean z);

    boolean whenBackPressedExit();
}
