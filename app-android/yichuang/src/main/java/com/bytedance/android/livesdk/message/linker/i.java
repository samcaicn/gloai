package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.live.base.model.user.x;

/* compiled from: _LinkerApplyStrongReminderContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class i implements com.bytedance.android.tools.pbadapter.a.b<c> {
    public static c a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        c cVar = new c();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cVar;
            }
            if (b == 1) {
                cVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                cVar.b = x.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
