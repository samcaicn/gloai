package com.bytedance.android.livesdk.rank.model;

import java.util.ArrayList;

/* compiled from: _PopularStatus_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class p implements com.bytedance.android.tools.pbadapter.a.b<h> {
    public static h a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h hVar = new h();
        hVar.d = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return hVar;
            }
            if (b == 1) {
                hVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                hVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                hVar.c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 4) {
                hVar.d.add(Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar)));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
