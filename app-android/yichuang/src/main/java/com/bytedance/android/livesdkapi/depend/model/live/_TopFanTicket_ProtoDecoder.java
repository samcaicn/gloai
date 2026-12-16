package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TopFanTicket_ProtoDecoder implements b<TopFanTicket> {
    public static TopFanTicket decodeStatic(g gVar) throws Exception {
        TopFanTicket topFanTicket = new TopFanTicket();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return topFanTicket;
            }
            if (b == 1) {
                topFanTicket.fanTicket = h.c(gVar);
            } else if (b == 2) {
                topFanTicket.user = x.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TopFanTicket decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
