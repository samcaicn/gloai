package com.bytedance.android.livesdk.gift.model;

import java.util.ArrayList;

/* compiled from: _GiftExtraList_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class o implements com.bytedance.android.tools.pbadapter.a.b<GiftExtraList> {
    public static GiftExtraList a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GiftExtraList giftExtraList = new GiftExtraList();
        giftExtraList.giftExtras = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return giftExtraList;
            }
            if (b == 2) {
                giftExtraList.giftExtras.add(_GiftExtraInfo_ProtoDecoder.decodeStatic(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final GiftExtraList decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
