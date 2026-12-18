package com.ss.android.b.b_;

/* compiled from: BlackRoomItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a {
    protected boolean a;
    protected int b = 0;
    protected long c;

    public abstract String d();

    public boolean a() {
        return this.a;
    }

    public boolean b() {
        if (a()) {
            return false;
        }
        this.a = true;
        this.b++;
        this.c = System.currentTimeMillis();
        return true;
    }

    public int c() {
        return this.b;
    }

    public String toString() {
        return "BlackRoomItem{name=" + d() + "lockedCount=" + this.b + ", inBlackRoom=" + this.a + '}';
    }
}
