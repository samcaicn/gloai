package com.bytedance.android.livesdk.message.model;

import java.util.ArrayList;

/* compiled from: _NotifyHighlightInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hn implements com.bytedance.android.tools.pbadapter.a.b<cv> {
    public static cv a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cv cvVar = new cv();
        cvVar.b = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cvVar;
            }
            if (b == 1) {
                cvVar.b.add(com.bytedance.android.livesdk.chatroom.model.ba.a(gVar));
            } else if (b == 2) {
                cvVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cv decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
