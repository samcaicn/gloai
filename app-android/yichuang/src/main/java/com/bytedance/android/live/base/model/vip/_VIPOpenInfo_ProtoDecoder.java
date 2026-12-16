package com.bytedance.android.live.base.model.vip;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _VIPOpenInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<VIPOpenInfo> {
    public static VIPOpenInfo decodeStatic(g gVar) throws Exception {
        VIPOpenInfo vIPOpenInfo = new VIPOpenInfo();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return vIPOpenInfo;
            }
            if (b2 == 1) {
                vIPOpenInfo.openPrice = h.c(gVar);
            } else if (b2 == 2) {
                vIPOpenInfo.reNewPrice = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final VIPOpenInfo m50decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
