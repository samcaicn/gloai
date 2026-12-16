package com.bytedance.android.livesdk.rank.model;

import java.util.ArrayList;

/* compiled from: _DailyRankResult_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class o implements com.bytedance.android.tools.pbadapter.a.b<b> {
    public static b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        b bVar = new b();
        bVar.c = new ArrayList();
        bVar.a = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        bVar.a.add(q.a(gVar));
                        break;
                    case 2:
                        bVar.b = q.a(gVar);
                        break;
                    case 3:
                        bVar.c.add(q.a(gVar));
                        break;
                    case 4:
                        bVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        bVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        bVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        bVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        bVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 9:
                        bVar.i = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 10:
                        bVar.j = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 11:
                        bVar.k = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 12:
                        bVar.l = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 13:
                        bVar.m = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 14:
                        bVar.n = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 15:
                        bVar.p = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 16:
                        bVar.q = q.a(gVar);
                        break;
                    case 17:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 18:
                        bVar.s = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 19:
                        bVar.r = q.a(gVar);
                        break;
                    case 20:
                        bVar.o = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return bVar;
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
