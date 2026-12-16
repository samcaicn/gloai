package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.chatroom.model.ae;

/* compiled from: _LuckyBoxRushResult_GiftGuide_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class aw implements com.bytedance.android.tools.pbadapter.a.b<ae.a> {
    public static ae.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ae.a aVar = new ae.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 2:
                        aVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        aVar.d = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 4:
                        aVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        aVar.f = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 6:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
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
    public final ae.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
