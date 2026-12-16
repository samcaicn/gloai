package com.bytedance.android.live.base.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _ShortTouchBigCard_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<g> {
    public static g decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        g gVar2 = new g();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return gVar2;
            }
            if (b2 == 1) {
                gVar2.f2199a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b2 == 2) {
                gVar2.f2200b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b2 == 3) {
                gVar2.f2201c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b2 == 4) {
                gVar2.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b2 == 5) {
                gVar2.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final g m42decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
