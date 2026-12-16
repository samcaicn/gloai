package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.chatroom.model.ad;

/* compiled from: _LuckyBoxRushListResult_Result_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class av implements com.bytedance.android.tools.pbadapter.a.b<ad.a> {
    public static ad.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ad.a aVar = new ad.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                aVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                aVar.b = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 4) {
                aVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ad.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
