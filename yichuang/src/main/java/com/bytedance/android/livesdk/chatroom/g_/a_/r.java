package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.google.gson.annotations.SerializedName;

/* compiled from: LinkmicSetting.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r {

    @SerializedName("key")
    public int a;

    @SerializedName("value")
    public int b;

    public boolean a() {
        int i = this.b;
        return i == 0 || i == 1;
    }

    public String toString() {
        return "{key=" + this.a + ", value=" + this.b + '}';
    }
}
