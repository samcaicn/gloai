package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.au;

/* compiled from: _GameInviteMessage_SwitchExtraBase_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fs implements com.bytedance.android.tools.pbadapter.a.b<au.c> {
    public static au.c a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        au.c cVar = new au.c();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cVar;
            }
            if (b == 1) {
                cVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final au.c decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
