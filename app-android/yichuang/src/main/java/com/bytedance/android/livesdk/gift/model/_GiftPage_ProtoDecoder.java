package com.bytedance.android.livesdk.gift.model;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftPage_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftPage> {
    public static GiftPage decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftPage giftPage = new GiftPage();
        giftPage.gifts = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        giftPage.pageType = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 2:
                        giftPage.pageName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        giftPage.gifts.add(_Gift_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 4:
                        giftPage.display = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 5:
                        giftPage.operation = _GiftOperation_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        giftPage.eventName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return giftPage;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftPage m324decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
