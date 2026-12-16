package com.bytedance.android.live.base.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _RankUser_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d implements com.bytedance.android.tools.pbadapter.a.b<b> {
    public static b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        b bVar = new b();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return bVar;
            }
            if (b2 == 1) {
                bVar.f2224c = m.a(gVar);
            } else if (b2 == 2) {
                bVar.e = (int) h.c(gVar);
            } else if (b2 == 3) {
                bVar.f2222a = h.d(gVar);
            } else if (b2 == 4) {
                bVar.f2223b = h.d(gVar);
            } else if (b2 == 5) {
                bVar.d = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
