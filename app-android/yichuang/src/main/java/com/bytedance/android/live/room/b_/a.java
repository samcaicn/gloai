package com.bytedance.android.live.room.b_;

import com.bytedance.android.live.base.model.user.User;

/* compiled from: CrossRoomGift.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private String a;
    private User b;
    private long c;
    private long d = System.currentTimeMillis();

    public a(String str, User user, long j) {
        this.a = str;
        this.b = user;
        this.c = j;
    }

    public String a() {
        return this.a;
    }

    public User b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public boolean d() {
        return System.currentTimeMillis() - this.d > 15000;
    }

    public a e() {
        a aVar = new a(this.a, this.b, this.c);
        aVar.d = this.d;
        return aVar;
    }
}
