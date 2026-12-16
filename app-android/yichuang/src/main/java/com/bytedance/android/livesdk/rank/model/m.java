package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.x;

/* compiled from: _CurrentRankItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class m implements com.bytedance.android.tools.pbadapter.a.b<a> {
    public static a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        a aVar = new a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.b = x.a(gVar);
            } else if (b == 2) {
                aVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                aVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                aVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 5) {
                aVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 7) {
                aVar.g = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
