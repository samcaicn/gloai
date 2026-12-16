package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _RankEntranceMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hu implements com.bytedance.android.tools.pbadapter.a.b<RankEntranceMessage> {
    public static RankEntranceMessage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankEntranceMessage rankEntranceMessage = new RankEntranceMessage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankEntranceMessage;
            }
            if (b == 1) {
                rankEntranceMessage.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                rankEntranceMessage.rankEntranceInfo = com.bytedance.android.livesdk.rank.n.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankEntranceMessage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
