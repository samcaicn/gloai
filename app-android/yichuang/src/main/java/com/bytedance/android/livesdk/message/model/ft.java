package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.au;

/* compiled from: _GameInviteMessage_SwitchExtraForOpen_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ft implements com.bytedance.android.tools.pbadapter.a.b<au.d> {
    public static au.d a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        au.d dVar = new au.d();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dVar;
            }
            if (b == 1) {
                dVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final au.d decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
