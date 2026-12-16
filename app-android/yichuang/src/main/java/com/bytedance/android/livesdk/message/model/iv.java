package com.bytedance.android.livesdk.message.model;

/* compiled from: _TextEffect_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class iv implements com.bytedance.android.tools.pbadapter.a.b<el> {
    public static el a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        el elVar = new el();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return elVar;
            }
            if (b == 1) {
                elVar.a = iu.a(gVar);
            } else if (b == 2) {
                elVar.b = iu.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final el decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
