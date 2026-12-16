package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.bz;

/* compiled from: _LinkMicGuideMessage_AnchorGuideInfoItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gt implements com.bytedance.android.tools.pbadapter.a.b<bz.b> {
    public static bz.b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bz.b bVar = new bz.b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.b = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 2) {
                bVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bz.b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
