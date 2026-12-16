package com.bytedance.android.live.base.model.b;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _FeedBanner_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class e implements com.bytedance.android.tools.pbadapter.a.b<a> {
    public static a a(g gVar) throws Exception {
        a aVar = new a();
        aVar.f2167c = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        aVar.j = h.d(gVar);
                        break;
                    case 2:
                        aVar.f2166b = h.d(gVar);
                        break;
                    case 3:
                        aVar.f2167c.add(h.d(gVar));
                        break;
                    case 4:
                        aVar.d = h.d(gVar);
                        break;
                    case 5:
                        aVar.e = (int) h.c(gVar);
                        break;
                    case 6:
                        aVar.f = (int) h.c(gVar);
                        break;
                    case 7:
                    case 10:
                    default:
                        h.f(gVar);
                        break;
                    case 8:
                        aVar.f2165a = h.c(gVar);
                        break;
                    case 9:
                        aVar.g = h.d(gVar);
                        break;
                    case 11:
                        aVar.k = (int) h.c(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a decode(g gVar) throws Exception {
        return a(gVar);
    }
}
