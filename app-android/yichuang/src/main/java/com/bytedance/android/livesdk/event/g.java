package com.bytedance.android.livesdk.event;

/* compiled from: LiveRealStartEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    public int a;
    public int b;
    public String c;
    public int d;

    public g(int i, int i2, String str, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
    }

    public boolean a() {
        return this.a == 3 && this.b == 1;
    }

    public boolean b() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return this.b == 1;
        }
        return a();
    }

    public boolean c() {
        boolean b = b();
        return this.a == 3 ? b && this.d == 1 : b;
    }
}
