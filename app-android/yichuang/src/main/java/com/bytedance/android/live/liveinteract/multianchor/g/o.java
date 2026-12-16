package com.bytedance.android.live.liveinteract.multianchor.g;

/* compiled from: _LinkmicPositionItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class o implements com.bytedance.android.tools.pbadapter.a.b<g> {
    public static g a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        g gVar2 = new g();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return gVar2;
            }
            if (b2 == 1) {
                gVar2.f5662a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b2 == 2) {
                gVar2.f5663b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
