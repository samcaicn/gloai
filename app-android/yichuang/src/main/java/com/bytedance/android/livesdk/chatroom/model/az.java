package com.bytedance.android.livesdk.chatroom.model;

/* compiled from: _MagicBoxDescription_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class az implements com.bytedance.android.tools.pbadapter.a.b<ag> {
    public static ag a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ag agVar = new ag();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return agVar;
            }
            if (b == 1) {
                agVar.a = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 2) {
                agVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ag decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
