package com.bytedance.android.livesdk.gift.b.a;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _FreeCellData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c implements com.bytedance.android.tools.pbadapter.a.b<a> {
    public static a a(g gVar) throws Exception {
        a aVar = new a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.b = h.c(gVar);
                        break;
                    case 2:
                        aVar.c = h.c(gVar);
                        break;
                    case 3:
                        aVar.d = h.c(gVar);
                        break;
                    case 4:
                        aVar.e = h.c(gVar);
                        break;
                    case 5:
                        aVar.f = h.c(gVar);
                        break;
                    case 6:
                        aVar.g = h.c(gVar);
                        break;
                    case 7:
                        aVar.h = h.a(gVar);
                        break;
                    case 8:
                        aVar.i = h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        aVar.j = x.a(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        aVar.k = h.c(gVar);
                        break;
                    case 11:
                        aVar.l = h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        aVar.m = h.c(gVar);
                        break;
                    case 13:
                        aVar.a = h.c(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a decode(g gVar) throws Exception {
        return a(gVar);
    }
}
