package com.bytedance.android.live.base.model.rank;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _SimpleRoom_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<c> {
    public static c decodeStatic(g gVar) throws Exception {
        c cVar = new c();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return cVar;
            }
            if (b2 == 1) {
                cVar.f2260a = Long.valueOf(h.c(gVar));
            } else if (b2 == 2) {
                cVar.f2261b = h.d(gVar);
            } else if (b2 == 5) {
                cVar.f2262c = h.d(gVar);
            } else if (b2 == 6) {
                cVar.d = h.c(gVar);
            } else if (b2 == 20) {
                cVar.e = m.a(gVar);
            } else if (b2 == 110) {
                cVar.f = h.d(gVar);
            } else if (b2 == 118) {
                cVar.g = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final c m49decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
