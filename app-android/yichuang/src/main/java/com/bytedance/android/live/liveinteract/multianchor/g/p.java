package com.bytedance.android.live.liveinteract.multianchor.g;

/* compiled from: _ListUserContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class p implements com.bytedance.android.tools.pbadapter.a.b<h> {
    public static h a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h hVar = new h();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return hVar;
            }
            if (b2 == 1) {
                hVar.f5667a = t.a(gVar);
            } else if (b2 == 2) {
                hVar.f5668b = s.a(gVar);
            } else if (b2 == 3) {
                hVar.f5669c = r.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
