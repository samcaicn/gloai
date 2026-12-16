package com.android.ttcjpaysdk.base.service;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayWXPaymentService extends ICJPayBasisPaymentService {
    void endSession();

    boolean isWXUnInstalled(Context context, String str);
}
