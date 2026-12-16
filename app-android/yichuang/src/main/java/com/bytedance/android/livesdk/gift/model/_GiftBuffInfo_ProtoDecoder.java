package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftBuffInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftBuffInfo> {
    public static GiftBuffInfo decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftBuffInfo giftBuffInfo = new GiftBuffInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        giftBuffInfo.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        giftBuffInfo.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        giftBuffInfo.c = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 4:
                        giftBuffInfo.d = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 5:
                        giftBuffInfo.e = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 6:
                        giftBuffInfo.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        giftBuffInfo.g = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 8:
                        giftBuffInfo.h = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        giftBuffInfo.i = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return giftBuffInfo;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftBuffInfo m321decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
