package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.dd;

/* compiled from: _PrizeNoticeMessage_ImageInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hs implements com.bytedance.android.tools.pbadapter.a.b<dd.a> {
    public static dd.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dd.a aVar = new dd.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 2:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        aVar.c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        aVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        aVar.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        aVar.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 7:
                        aVar.g = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 8:
                        aVar.h = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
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
    public final dd.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
