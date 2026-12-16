package com.bytedance.android.livesdk.message.model;

/* compiled from: _RoomNotifyMessageExtra_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ih implements com.bytedance.android.tools.pbadapter.a.b<ea> {
    public static ea a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ea eaVar = new ea();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return eaVar;
            }
            if (b == 1) {
                eaVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                eaVar.a = ig.a(gVar);
            } else if (b == 3) {
                eaVar.b = hn.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ea decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
