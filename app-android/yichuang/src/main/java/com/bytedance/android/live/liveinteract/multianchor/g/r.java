package com.bytedance.android.live.liveinteract.multianchor.g;

/* compiled from: _ListUserLinkmicAudienceContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class r implements com.bytedance.android.tools.pbadapter.a.b<j> {
    public static j a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        j jVar = new j();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        jVar.f5673a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 2:
                        jVar.f5674b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 3:
                        jVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        jVar.f5675c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        jVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        jVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        jVar.i = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        jVar.f = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 9:
                        jVar.g = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 10:
                        jVar.j = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return jVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
