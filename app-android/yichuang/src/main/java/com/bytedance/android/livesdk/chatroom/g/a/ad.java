package com.bytedance.android.livesdk.chatroom.g.a;

/* compiled from: _LinkmicSetting_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ad implements com.bytedance.android.tools.pbadapter.a.b<r> {
    public static r a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        r rVar = new r();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rVar;
            }
            if (b == 1) {
                rVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                rVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final r decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
