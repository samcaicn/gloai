package com.bytedance.android.livesdk.chatroom.g.a;

/* compiled from: _RivalExtraInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ae implements com.bytedance.android.tools.pbadapter.a.b<u> {
    public static u a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        u uVar = new u();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return uVar;
            }
            if (b == 1) {
                uVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                uVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                uVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                uVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 8) {
                uVar.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final u decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
