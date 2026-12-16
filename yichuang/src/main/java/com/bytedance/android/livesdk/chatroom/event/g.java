package com.bytedance.android.livesdk.chatroom.event;

import com.google.gson.annotations.SerializedName;

/* compiled from: CommentReportModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g {

    @SerializedName("reported_user_id")
    private String a;

    @SerializedName("reported_sec_user_id")
    private String b;

    @SerializedName("reported_comment")
    private String c;

    @SerializedName("msg_id")
    private long d;

    @SerializedName("type")
    private int e;

    public g() {
    }

    public g(String str, String str2, long j, int i) {
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = i;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public int getType() {
        return this.e;
    }
}
