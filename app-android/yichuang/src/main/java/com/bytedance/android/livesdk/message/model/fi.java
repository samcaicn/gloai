package com.bytedance.android.livesdk.message.model;

/* compiled from: _Contributor_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fi implements com.bytedance.android.tools.pbadapter.a.b<z> {
    public static z a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        z zVar = new z();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return zVar;
            }
            if (b == 1) {
                zVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                zVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                zVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                zVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 5) {
                zVar.e = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final z decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
