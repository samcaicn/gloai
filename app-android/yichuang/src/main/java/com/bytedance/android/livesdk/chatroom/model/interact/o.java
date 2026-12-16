package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;

/* compiled from: SearchHintResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class o<T, R extends Extra> {

    @SerializedName("errno")
    public String a;

    @SerializedName("data")
    public T b;

    @SerializedName("extra")
    public R c;

    @SerializedName("log_id")
    public String d;

    @SerializedName("msg")
    public String e;
}
