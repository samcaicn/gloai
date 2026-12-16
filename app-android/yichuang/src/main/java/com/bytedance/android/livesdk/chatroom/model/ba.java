package com.bytedance.android.livesdk.chatroom.model;

/* compiled from: _NotifyHighlightContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ba implements com.bytedance.android.tools.pbadapter.a.b<ai> {
    public static ai a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ai aiVar = new ai();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aiVar;
            }
            if (b == 1) {
                aiVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                aiVar.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ai decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
