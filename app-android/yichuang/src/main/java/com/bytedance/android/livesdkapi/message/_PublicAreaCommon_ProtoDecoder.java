package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _PublicAreaCommon_ProtoDecoder implements b<PublicAreaCommon> {
    public static PublicAreaCommon decodeStatic(g gVar) throws Exception {
        PublicAreaCommon publicAreaCommon = new PublicAreaCommon();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return publicAreaCommon;
            }
            if (b == 1) {
                publicAreaCommon.userLabel = m.a(gVar);
            } else if (b == 2) {
                publicAreaCommon.userConsume = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final PublicAreaCommon decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
