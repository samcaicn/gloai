package com.umeng.analytics.pro;

import android.content.Context;
import q.d.b.e.b.a;

/* compiled from: LenovoDeviceIdSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ba implements av {
    private static final int a = 1;
    private q.d.b.e.b.a b;
    private boolean c = false;
    private boolean d = false;

    @Override // com.umeng.analytics.pro.av
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.c) {
            q.d.b.e.b.a aVar = new q.d.b.e.b.a();
            this.b = aVar;
            this.d = aVar.a(context, (a.b) null) == 1;
            this.c = true;
        }
        bh.a("getOAID", "isSupported", Boolean.valueOf(this.d));
        if (this.d && this.b.h()) {
            return this.b.b();
        }
        return null;
    }
}
