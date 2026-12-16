package com.bytedance.android.livesdk.message.model;

/* compiled from: _RcmUser_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hx implements com.bytedance.android.tools.pbadapter.a.b<dl> {
    public static dl a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dl dlVar = new dl();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dlVar;
            }
            if (b == 1) {
                dlVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 2) {
                dlVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                dlVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                dlVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 5) {
                dlVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dl decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
