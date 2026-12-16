package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomNotifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dz extends i {

    @SerializedName("content")
    String a;

    @SerializedName("notify_type")
    long b;
    int c;

    @SerializedName("schema")
    String d = "";

    @SerializedName("extra")
    ea e;

    @SerializedName("user")
    User f;
    int g;

    public dz() {
        this.type = MessageType.ROOM_NOTIFY;
    }

    public long a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public void a(String str) {
        this.d = str;
    }

    public ea d() {
        return this.e;
    }

    public void a(ea eaVar) {
        this.e = eaVar;
    }

    public User e() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    public int f() {
        return this.g;
    }

    public void a(int i) {
        this.g = i;
    }
}
