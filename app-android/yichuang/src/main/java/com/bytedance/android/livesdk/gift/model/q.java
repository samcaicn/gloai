package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _SendGiftResult_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class q implements com.bytedance.android.tools.pbadapter.a.b<j> {
    public static j a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        j jVar = new j();
        jVar.o = new ArrayList();
        jVar.r = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        jVar.b = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        jVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        jVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        jVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        jVar.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        jVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        jVar.j = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        jVar.k = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        jVar.m = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        jVar.n = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 11:
                        jVar.o.add(_Prop_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        jVar.l = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 13:
                        jVar.p = com.bytedance.android.livesdk.gift.b.a.c.a(gVar);
                        break;
                    case 14:
                        jVar.q = l.a(gVar);
                        break;
                    case 15:
                        jVar.r.add(p.a(gVar));
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        jVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 17:
                        jVar.i = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return jVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
