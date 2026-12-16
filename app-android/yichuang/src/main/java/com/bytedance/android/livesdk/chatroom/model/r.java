package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: GuardBean.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r {

    @SerializedName("type")
    private int a;

    @SerializedName("level")
    private long b;

    @SerializedName("status")
    private int c;

    @SerializedName("total_days")
    private long d;

    @SerializedName("current_period")
    private a e;

    /* compiled from: GuardBean.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("expire_at")
        private long a;

        @SerializedName("started_at")
        private long b;
    }

    public int getType() {
        return this.a;
    }

    public int a() {
        return this.c;
    }
}
