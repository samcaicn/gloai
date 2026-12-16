package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.x;
import java.util.ArrayList;

/* compiled from: _RankItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class q implements com.bytedance.android.tools.pbadapter.a.b<i> {
    public static i a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        i iVar = new i();
        iVar.i = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        iVar.a = x.a(gVar);
                        break;
                    case 2:
                        iVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        iVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        iVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        iVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        iVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        iVar.g = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        iVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 9:
                        iVar.i.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
                        break;
                    case 10:
                        iVar.k = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return iVar;
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
