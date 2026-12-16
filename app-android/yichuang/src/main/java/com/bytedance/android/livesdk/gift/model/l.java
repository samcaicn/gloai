package com.bytedance.android.livesdk.gift.model;

/* compiled from: _GameGiftData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class l implements com.bytedance.android.tools.pbadapter.a.b<a> {
    public static a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        a aVar = new a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.a = k.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
