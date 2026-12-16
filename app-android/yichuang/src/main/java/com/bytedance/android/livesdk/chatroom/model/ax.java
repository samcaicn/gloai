package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;

/* compiled from: _LuckyBoxRushResult_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ax implements com.bytedance.android.tools.pbadapter.a.b<ae> {
    public static ae a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ae aeVar = new ae();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aeVar;
            }
            if (b == 1) {
                aeVar.a = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 2) {
                aeVar.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 3) {
                aeVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 5) {
                aeVar.g = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 6) {
                aeVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 7) {
                aeVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b != 15) {
                switch (b) {
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        aeVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 11:
                        aeVar.f = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        aeVar.i = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                aeVar.j = aw.a(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ae decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
