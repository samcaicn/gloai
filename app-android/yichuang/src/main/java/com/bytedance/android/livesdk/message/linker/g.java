package com.bytedance.android.livesdk.message.linker;

/* compiled from: _AnchorLinkmicInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class g implements com.bytedance.android.tools.pbadapter.a.b<a> {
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
                aVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                aVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                aVar.c = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
