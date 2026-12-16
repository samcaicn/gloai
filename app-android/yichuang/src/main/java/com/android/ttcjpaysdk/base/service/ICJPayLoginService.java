package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayLoginService extends ICJPayService {
    void senselessCheckAndLogin(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, ITTCJPayCallback iTTCJPayCallback);

    void senselessLogin(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ITTCJPayCallback iTTCJPayCallback);
}
