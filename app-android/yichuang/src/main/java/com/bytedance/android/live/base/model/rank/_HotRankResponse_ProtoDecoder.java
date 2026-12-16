package com.bytedance.android.live.base.model.rank;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _HotRankResponse_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<b> {
    public static b decodeStatic(g gVar) throws Exception {
        b bVar = new b();
        bVar.f2258a = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return bVar;
            }
            if (b2 == 1) {
                bVar.f2258a.add(_FeedRankItem_ProtoDecoder.decodeStatic(gVar));
            } else if (b2 == 3) {
                bVar.f2259b = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final b m48decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
