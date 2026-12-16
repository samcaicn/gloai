package com.bytedance.android.livesdk.message.model;

/* compiled from: _GiftVoteResult_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ga implements com.bytedance.android.tools.pbadapter.a.b<be> {
    public static be a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        be beVar = new be();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return beVar;
            }
            if (b == 1) {
                beVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                beVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                beVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 4) {
                beVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final be decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
