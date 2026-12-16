package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.livesdk.gift.b.a.e;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _GiftsInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class m implements b<d> {
    public static d a(g gVar) throws Exception {
        d dVar = new d();
        dVar.j = new ArrayList();
        dVar.b = new ArrayList();
        dVar.f = new ArrayList();
        dVar.i = new ArrayList();
        dVar.c = new ArrayList();
        dVar.l = new ArrayList();
        dVar.h = new ArrayList();
        dVar.g = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        dVar.d = h.c(gVar);
                        break;
                    case 2:
                        dVar.c.add(Long.valueOf(h.c(gVar)));
                        break;
                    case 3:
                        dVar.a = h.c(gVar);
                        break;
                    case 4:
                        dVar.e = h.d(gVar);
                        break;
                    case 5:
                        dVar.b.add(k.a(gVar));
                        break;
                    case 6:
                        dVar.f.add(e.a(gVar));
                        break;
                    case 7:
                        dVar.h.add(Long.valueOf(h.c(gVar)));
                        break;
                    case 8:
                        dVar.g.add(n.a(gVar));
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        dVar.i.add(Long.valueOf(h.c(gVar)));
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                    default:
                        h.f(gVar);
                        break;
                    case 11:
                        dVar.k = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        dVar.j.add(Long.valueOf(h.c(gVar)));
                        break;
                    case 13:
                        dVar.l.add(j.a(gVar));
                        break;
                }
            } else {
                gVar.a(a);
                return dVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d decode(g gVar) throws Exception {
        return a(gVar);
    }
}
