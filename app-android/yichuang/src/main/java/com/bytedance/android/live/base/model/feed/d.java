package com.bytedance.android.live.base.model.feed;

import com.bytedance.android.live.base.model.b.f;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _FeedExtra_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d implements com.bytedance.android.tools.pbadapter.a.b<a> {
    public static a a(g gVar) throws Exception {
        a aVar = new a();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        aVar.d = c.a(gVar);
                        break;
                    case 2:
                        aVar.hasMore = h.a(gVar);
                        break;
                    case 3:
                        aVar.f2192a = h.c(gVar);
                        break;
                    case 4:
                        aVar.e = h.c(gVar);
                        break;
                    case 5:
                        aVar.h = (int) h.c(gVar);
                        break;
                    case 6:
                        aVar.g = com.bytedance.android.live.base.model.b.d.a(gVar);
                        break;
                    case 7:
                        aVar.f2193b = f.a(gVar);
                        break;
                    case 8:
                        aVar.f2194c = h.d(gVar);
                        break;
                    default:
                        h.f(gVar);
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
