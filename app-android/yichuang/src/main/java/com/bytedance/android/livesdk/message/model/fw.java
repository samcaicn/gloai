package com.bytedance.android.livesdk.message.model;

import java.util.ArrayList;

/* compiled from: _GiftIMPriority_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fw implements com.bytedance.android.tools.pbadapter.a.b<ba> {
    public static ba a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ba baVar = new ba();
        baVar.a = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return baVar;
            }
            if (b == 1) {
                baVar.a.add(Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar)));
            } else if (b == 2) {
                baVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                baVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ba decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
