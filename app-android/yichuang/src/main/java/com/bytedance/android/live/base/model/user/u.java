package com.bytedance.android.live.base.model.user;

/* compiled from: _UserAttr_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class u implements com.bytedance.android.tools.pbadapter.a.b<k> {
    public static k a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        k kVar = new k();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return kVar;
            }
            if (b2 == 1) {
                kVar.f2288a = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b2 == 2) {
                kVar.f2289b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final k decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
