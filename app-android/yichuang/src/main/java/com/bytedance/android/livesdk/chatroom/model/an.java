package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _BannerCollapseInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class an implements com.bytedance.android.tools.pbadapter.a.b<h> {
    public static h a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h hVar = new h();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return hVar;
            }
            if (b == 1) {
                hVar.a = _Text_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                hVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 3) {
                hVar.d = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 4) {
                hVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
