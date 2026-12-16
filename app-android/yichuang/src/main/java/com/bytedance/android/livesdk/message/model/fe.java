package com.bytedance.android.livesdk.message.model;

/* compiled from: _CeremonyEffect_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fe implements com.bytedance.android.tools.pbadapter.a.b<q> {
    public static q a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        q qVar = new q();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return qVar;
            }
            if (b == 1) {
                qVar.a = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 2) {
                qVar.b = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final q decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
