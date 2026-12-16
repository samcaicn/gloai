package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.eo;

/* compiled from: _ToolbarItemMessage_ToolbarItemBehaviourParam_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ja implements com.bytedance.android.tools.pbadapter.a.b<eo.b> {
    public static eo.b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eo.b bVar = new eo.b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                bVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eo.b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
