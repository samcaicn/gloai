package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.ce;

/* compiled from: _LinkOChannelMessage_LinkOChannelKickOutGuestContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hb implements com.bytedance.android.tools.pbadapter.a.b<ce.b> {
    public static ce.b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ce.b bVar = new ce.b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                bVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ce.b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
