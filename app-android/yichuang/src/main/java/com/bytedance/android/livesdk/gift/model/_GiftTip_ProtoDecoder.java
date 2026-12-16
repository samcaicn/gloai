package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _GiftTip_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<GiftTip> {
    public static GiftTip decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftTip giftTip = new GiftTip();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return giftTip;
            }
            if (b == 1) {
                giftTip.displayText = _Text_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                giftTip.backgroundColor = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                giftTip.perfixImage = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final GiftTip m327decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
