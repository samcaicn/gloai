package com.umeng.analytics.pro;

import android.content.Context;

/* compiled from: MeizuDeviceIdSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class bb implements av {
    @Override // com.umeng.analytics.pro.av
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        boolean a = q.d.b.b.a.a.b.a();
        bh.a("getOAID", "isSupported", Boolean.valueOf(a));
        if (a) {
            return q.d.b.b.a.a.b.b(context);
        }
        return null;
    }
}
