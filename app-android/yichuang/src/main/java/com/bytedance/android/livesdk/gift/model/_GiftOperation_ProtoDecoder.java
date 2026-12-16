package com.bytedance.android.livesdk.gift.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftOperation_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftOperation> {
    public static GiftOperation decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftOperation giftOperation = new GiftOperation();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        giftOperation.leftImage = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 2:
                        giftOperation.rightImage = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 3:
                        giftOperation.title = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        giftOperation.titleColor = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        giftOperation.titleSize = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        giftOperation.schemeUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        giftOperation.eventName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return giftOperation;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftOperation m323decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
