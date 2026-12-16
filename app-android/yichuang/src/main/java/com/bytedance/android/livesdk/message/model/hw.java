package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _RankListAwardMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hw implements com.bytedance.android.tools.pbadapter.a.b<RankListAwardMessage> {
    public static RankListAwardMessage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankListAwardMessage rankListAwardMessage = new RankListAwardMessage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankListAwardMessage;
            }
            if (b == 1) {
                rankListAwardMessage.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                rankListAwardMessage.giftAssetId = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                rankListAwardMessage.effectOpen = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 4) {
                rankListAwardMessage.rankType = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 5) {
                rankListAwardMessage.rank = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankListAwardMessage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
