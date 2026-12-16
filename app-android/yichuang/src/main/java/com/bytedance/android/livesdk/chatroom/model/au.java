package com.bytedance.android.livesdk.chatroom.model;

import java.util.ArrayList;

/* compiled from: _LuckyBoxRushListResult_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class au implements com.bytedance.android.tools.pbadapter.a.b<ad> {
    public static ad a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ad adVar = new ad();
        adVar.f = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return adVar;
            }
            if (b == 1) {
                adVar.a = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 2) {
                adVar.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 3) {
                adVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 5) {
                adVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 6) {
                adVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 7) {
                adVar.f.add(av.a(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ad decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
