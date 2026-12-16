package com.bytedance.android.live.base.model.b;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _RankRoundBanner_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class f implements com.bytedance.android.tools.pbadapter.a.b<c> {
    public static c a(g gVar) throws Exception {
        c cVar = new c();
        cVar.f2172b = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return cVar;
            }
            if (b2 == 1) {
                cVar.f2172b.add(com.bytedance.android.live.base.model.live.e.a(gVar));
            } else if (b2 == 2) {
                cVar.f2171a = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c decode(g gVar) throws Exception {
        return a(gVar);
    }
}
