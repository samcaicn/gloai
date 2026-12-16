package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.el;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _TextEffect_Detail_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class iu implements com.bytedance.android.tools.pbadapter.a.b<el.a> {
    public static el.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        el.a aVar = new el.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        aVar.c = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 4:
                        aVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        aVar.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        aVar.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 7:
                        aVar.g = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 8:
                        aVar.h = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        aVar.i = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        aVar.j = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 11:
                        aVar.k = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        aVar.l = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 13:
                        aVar.m = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 14:
                        aVar.n = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 15:
                        aVar.o = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final el.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
