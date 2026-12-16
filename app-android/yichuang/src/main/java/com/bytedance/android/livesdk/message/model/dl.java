package com.bytedance.android.livesdk.message.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: RcmUser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dl {

    @SerializedName("user")
    public String a;

    @SerializedName("text_before_action")
    public String b;

    @SerializedName("text_after_action")
    public String c;

    @SerializedName("authentication_info")
    public String d;

    @SerializedName("edit_script")
    public String e;

    public String toString() {
        return "RcmUser{user='" + this.a + "', buttonBeforeText='" + this.b + "', buttonAfterText='" + this.c + "', authInfo='" + this.d + "', editScript='" + this.e + "'}";
    }
}
