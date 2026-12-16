package com.bytedance.android.live.liveinteract.multianchor.g;

/* compiled from: _ListUserExtra_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class q implements com.bytedance.android.tools.pbadapter.a.b<i> {
    public static i a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        i iVar = new i();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        iVar.f5670a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 2:
                        iVar.f5671b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 3:
                        iVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        iVar.f5672c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        iVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        iVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        iVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        iVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return iVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
