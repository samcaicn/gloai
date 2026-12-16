package com.bytedance.android.live.base.model.b;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _FeedBannerContainer_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d implements com.bytedance.android.tools.pbadapter.a.b<b> {
    public static b a(g gVar) throws Exception {
        b bVar = new b();
        bVar.f2168a = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        bVar.f2168a.add(e.a(gVar));
                        break;
                    case 2:
                        bVar.f2169b = (int) h.c(gVar);
                        break;
                    case 3:
                        bVar.f2170c = m.a(gVar);
                        break;
                    case 4:
                        bVar.d = h.d(gVar);
                        break;
                    case 5:
                        bVar.e = (int) h.c(gVar);
                        break;
                    case 6:
                        bVar.f = (int) h.c(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return bVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b decode(g gVar) throws Exception {
        return a(gVar);
    }
}
