package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.ca;

/* compiled from: _LinkMicMessage_InvitorInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gw implements com.bytedance.android.tools.pbadapter.a.b<ca.a> {
    public static ca.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ca.a aVar = new ca.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                aVar.b = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ca.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
