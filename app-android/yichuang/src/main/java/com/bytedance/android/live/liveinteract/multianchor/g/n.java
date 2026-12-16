package com.bytedance.android.live.liveinteract.multianchor.g;

import com.bytedance.android.live.base.model.user.x;

/* compiled from: _AnchorLinkUser_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class n implements com.bytedance.android.tools.pbadapter.a.b<e> {
    public static e a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        e eVar = new e();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return eVar;
            }
            if (b2 != 200) {
                switch (b2) {
                    case 1:
                        eVar.f5656a = x.a(gVar);
                        break;
                    case 2:
                        eVar.f5657b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        eVar.f5658c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        eVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        eVar.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        eVar.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 7:
                        eVar.g = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 8:
                        eVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 9:
                        eVar.i = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 10:
                        eVar.j = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 11:
                        eVar.s = p.a(gVar);
                        break;
                    case 12:
                        eVar.k = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 13:
                        eVar.l = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                eVar.r = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
