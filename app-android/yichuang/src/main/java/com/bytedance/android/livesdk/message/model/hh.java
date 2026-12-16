package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.cg;

/* compiled from: _LinkerContributeMessage_UserContribute_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hh implements com.bytedance.android.tools.pbadapter.a.b<cg.a> {
    public static cg.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cg.a aVar = new cg.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        aVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        aVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        aVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        aVar.f = com.bytedance.android.live.base.model.m.a(gVar);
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
    public final cg.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
