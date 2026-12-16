package com.bytedance.android.live.base.model.rank;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _FeedRankItem_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<a> {
    public static a decodeStatic(g gVar) throws Exception {
        a aVar = new a();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return aVar;
            }
            if (b2 == 1) {
                aVar.f2255a = x.a(gVar);
            } else if (b2 == 2) {
                aVar.f2256b = h.c(gVar);
            } else if (b2 == 3) {
                aVar.f2257c = h.c(gVar);
            } else if (b2 == 4) {
                aVar.d = h.d(gVar);
            } else if (b2 == 5) {
                aVar.e = h.d(gVar);
            } else if (b2 == 20) {
                aVar.f = _SimpleRoom_ProtoDecoder.decodeStatic(gVar);
            } else if (b2 == 21) {
                aVar.g = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final a m47decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
