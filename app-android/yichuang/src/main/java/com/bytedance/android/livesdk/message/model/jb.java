package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.eo;
import java.util.ArrayList;

/* compiled from: _ToolbarItemMessage_ToolbarItemBehaviourParams_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class jb implements com.bytedance.android.tools.pbadapter.a.b<eo.c> {
    public static eo.c a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eo.c cVar = new eo.c();
        cVar.b = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cVar;
            }
            if (b == 1) {
                cVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                cVar.b.add(ja.a(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eo.c decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
