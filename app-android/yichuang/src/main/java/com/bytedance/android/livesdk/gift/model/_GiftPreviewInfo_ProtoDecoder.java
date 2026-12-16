package com.bytedance.android.livesdk.gift.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftPreviewInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftPreviewInfo> {
    public static GiftPreviewInfo decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftPreviewInfo giftPreviewInfo = new GiftPreviewInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return giftPreviewInfo;
            }
            if (b == 1) {
                giftPreviewInfo.a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                giftPreviewInfo.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 3) {
                giftPreviewInfo.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                giftPreviewInfo.d = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftPreviewInfo m325decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
