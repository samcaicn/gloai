package com.bytedance.android.livesdk.gift.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _SubscribeGiftPackInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<SubscribeGiftPackInfo> {
    public static SubscribeGiftPackInfo decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        SubscribeGiftPackInfo subscribeGiftPackInfo = new SubscribeGiftPackInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return subscribeGiftPackInfo;
            }
            if (b == 1) {
                subscribeGiftPackInfo.relatedGiftId = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                subscribeGiftPackInfo.offlineTimeSecond = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                subscribeGiftPackInfo.leftScores = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 5) {
                subscribeGiftPackInfo.entranceSchemeUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 6) {
                subscribeGiftPackInfo.entranceSchemeUrlQueryParams = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final SubscribeGiftPackInfo m330decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
