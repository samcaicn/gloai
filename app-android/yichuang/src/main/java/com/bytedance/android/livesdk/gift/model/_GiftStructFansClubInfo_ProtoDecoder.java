package com.bytedance.android.livesdk.gift.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftStructFansClubInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<h> {
    public static h decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h hVar = new h();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return hVar;
            }
            if (b == 1) {
                hVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                hVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final h m326decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
