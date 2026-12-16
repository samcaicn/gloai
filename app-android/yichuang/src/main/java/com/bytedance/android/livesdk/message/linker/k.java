package com.bytedance.android.livesdk.message.linker;

/* compiled from: _LinkerSwitchSceneContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class k implements com.bytedance.android.tools.pbadapter.a.b<d> {
    public static d a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        d dVar = new d();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dVar;
            }
            if (b == 1) {
                dVar.a = l.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
