package com.bytedance.android.livesdk.message;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicSignal.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {

    @SerializedName("target_id")
    public String b;

    @SerializedName("target_uid")
    public String c;

    @SerializedName("target_uid_str")
    public String d;

    @SerializedName("send_id")
    public String e;

    @SerializedName("send_uid")
    public String f;

    @SerializedName("send_uid_str")
    public String g;

    @SerializedName("type")
    public int i;

    @SerializedName("ver")
    public String a = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;

    @SerializedName("priority")
    public int h = 1;
}
