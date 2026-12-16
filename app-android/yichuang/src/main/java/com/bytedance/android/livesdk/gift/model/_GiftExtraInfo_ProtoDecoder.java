package com.bytedance.android.livesdk.gift.model;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftExtraInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftExtraInfo> {
    public static GiftExtraInfo decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftExtraInfo giftExtraInfo = new GiftExtraInfo();
        giftExtraInfo.giftBuffInfos = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return giftExtraInfo;
            }
            if (b == 1) {
                giftExtraInfo.giftId = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                giftExtraInfo.subscribeGiftPackInfo = _SubscribeGiftPackInfo_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                giftExtraInfo.bannerGiftInfo = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                giftExtraInfo.giftBuffInfos.add(_GiftBuffInfo_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 5) {
                giftExtraInfo.giftHonorLevelUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftExtraInfo m322decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
