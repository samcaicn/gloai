package com.bytedance.android.livesdkapi.depend.model.live.pay;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PaidLiveData {
    public static final int RIGHT_NONE = 0;
    public static final int RIGHT_PAID = 1;
    public static final int RIGHT_WHITE = 2;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("view_right")
    public int viewRight;
}
