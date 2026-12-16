package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.chatroom.model.ac;

/* compiled from: _LuckyBoxResponse_MetaDescription_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class as implements com.bytedance.android.tools.pbadapter.a.b<ac.a> {
    public static ac.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ac.a aVar = new ac.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                aVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                aVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 4) {
                aVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ac.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
