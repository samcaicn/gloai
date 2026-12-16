package com.bytedance.android.live.base.model.user;

/* compiled from: _UserHonor_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class v implements com.bytedance.android.tools.pbadapter.a.b<m> {
    public static m a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        m mVar = new m();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        mVar.d = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 2:
                        mVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        mVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        mVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        mVar.k = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        mVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return mVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
