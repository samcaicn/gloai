package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;

/* compiled from: TaskRewardToast.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ej {
    public static int a = 0;
    public static int b = 1;

    @SerializedName("reward_type")
    public int c;

    @SerializedName("reward_amount")
    public long d = 0;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public String e = "";

    @SerializedName("tip")
    public String f = "";
}
