package com.bytedance.android.livesdk.gift.model;

/* compiled from: _GameGiftItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class n implements com.bytedance.android.tools.pbadapter.a.b<b> {
    public static b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        b bVar = new b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                bVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
