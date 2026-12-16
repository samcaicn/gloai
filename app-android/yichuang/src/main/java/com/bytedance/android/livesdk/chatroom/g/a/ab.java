package com.bytedance.android.livesdk.chatroom.g.a;

/* compiled from: _BattleRivalInviteButton_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ab implements com.bytedance.android.tools.pbadapter.a.b<k> {
    public static k a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        k kVar = new k();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return kVar;
            }
            if (b == 1) {
                kVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                kVar.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else if (b == 3) {
                kVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final k decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
