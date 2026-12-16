package com.bytedance.android.live.base.model.user;

/* compiled from: _PoiInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class t implements com.bytedance.android.tools.pbadapter.a.b<PoiInfo> {
    public static PoiInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        PoiInfo poiInfo = new PoiInfo();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return poiInfo;
            }
            if (b2 == 1) {
                poiInfo.poiPermission = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b2 == 2) {
                poiInfo.poiId = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b2 == 3) {
                poiInfo.poiName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b2 == 4) {
                poiInfo.poiIdStr = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final PoiInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
