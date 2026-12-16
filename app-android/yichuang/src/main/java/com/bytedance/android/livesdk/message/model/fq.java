package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.au;

/* compiled from: _GameInviteMessage_GameInvite_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fq implements com.bytedance.android.tools.pbadapter.a.b<au.a> {
    public static au.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        au.a aVar = new au.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = String.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar));
                        break;
                    case 2:
                        aVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        aVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        aVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        aVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        aVar.g = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        aVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final au.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
