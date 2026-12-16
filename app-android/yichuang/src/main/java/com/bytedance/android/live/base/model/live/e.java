package com.bytedance.android.live.base.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _Ranking_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class e implements com.bytedance.android.tools.pbadapter.a.b<c> {
    public static c a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        c cVar = new c();
        cVar.f2227c = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return cVar;
            }
            if (b2 == 1) {
                cVar.d = h.d(gVar);
            } else if (b2 == 2) {
                cVar.f2227c.add(d.a(gVar));
            } else if (b2 == 3) {
                cVar.f2226b = h.d(gVar);
            } else if (b2 == 4) {
                cVar.f2225a = m.a(gVar);
            } else if (b2 == 5) {
                cVar.e = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
