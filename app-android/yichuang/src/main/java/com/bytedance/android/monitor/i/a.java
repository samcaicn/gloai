package com.bytedance.android.monitor.i;

import android.content.Context;

/* compiled from: DefaultSettingManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    private static volatile a a;
    private d b;
    private c c;

    @Override // com.bytedance.android.monitor.i.b
    public void a(Context context) {
    }

    @Override // com.bytedance.android.monitor.i.b
    public void d() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.android.monitor.i.b
    public d b() {
        if (this.b == null) {
            this.b = new d();
        }
        return this.b;
    }

    @Override // com.bytedance.android.monitor.i.b
    public c c() {
        if (this.c == null) {
            this.c = new c();
        }
        return this.c;
    }
}
