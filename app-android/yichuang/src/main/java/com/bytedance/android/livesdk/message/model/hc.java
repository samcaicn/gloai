package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.ce;

/* compiled from: _LinkOChannelMessage_LinkOChannelShow10SecBeforeStartContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hc implements com.bytedance.android.tools.pbadapter.a.b<ce.c> {
    public static ce.c a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ce.c cVar = new ce.c();
        long a = gVar.a();
        while (gVar.b() != -1) {
            com.bytedance.android.tools.pbadapter.a.h.f(gVar);
        }
        gVar.a(a);
        return cVar;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ce.c decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
