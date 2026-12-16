package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.bm;

/* compiled from: _LinkMicArmiesMessage_UserArmies_UserArmy_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gj implements com.bytedance.android.tools.pbadapter.a.b<bm.a.C0172a> {
    public static bm.a.C0172a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bm.a.C0172a c0172a = new bm.a.C0172a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return c0172a;
            }
            if (b == 1) {
                c0172a.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                c0172a.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                c0172a.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                c0172a.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 5) {
                c0172a.e = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bm.a.C0172a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
