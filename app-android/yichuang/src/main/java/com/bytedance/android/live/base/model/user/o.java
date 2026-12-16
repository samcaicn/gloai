package com.bytedance.android.live.base.model.user;

/* compiled from: _BorderInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class o implements com.bytedance.android.tools.pbadapter.a.b<d> {
    public static d a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        d dVar = new d();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return dVar;
            }
            if (b2 == 1) {
                dVar.f2275a = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b2 == 2) {
                dVar.f2276b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
