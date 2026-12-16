package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftBanner_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftBanner> {
    public static GiftBanner decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftBanner giftBanner = new GiftBanner();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        giftBanner.a = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        giftBanner.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        giftBanner.c = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 4:
                        giftBanner.d = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 5:
                        giftBanner.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        giftBanner.f = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 7:
                        giftBanner.g = Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar));
                        break;
                    case 8:
                        giftBanner.h = Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar));
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return giftBanner;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftBanner m320decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
