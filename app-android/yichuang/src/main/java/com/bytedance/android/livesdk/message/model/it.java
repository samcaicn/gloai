package com.bytedance.android.livesdk.message.model;

/* compiled from: _TaskRewardToast_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class it implements com.bytedance.android.tools.pbadapter.a.b<ej> {
    public static ej a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ej ejVar = new ej();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return ejVar;
            }
            if (b == 3) {
                ejVar.c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 4) {
                ejVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 5) {
                ejVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 9) {
                ejVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ej decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
