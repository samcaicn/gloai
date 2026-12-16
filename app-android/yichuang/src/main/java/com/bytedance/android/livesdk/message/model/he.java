package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LinkOChannelMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class he implements com.bytedance.android.tools.pbadapter.a.b<ce> {
    public static ce a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ce ceVar = new ce();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return ceVar;
            }
            if (b == 1) {
                ceVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                ceVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                switch (b) {
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        ceVar.b = hd.a(gVar);
                        break;
                    case 11:
                        ceVar.c = hc.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        ceVar.d = hb.a(gVar);
                        break;
                    case 13:
                        ceVar.e = ha.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ce decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
