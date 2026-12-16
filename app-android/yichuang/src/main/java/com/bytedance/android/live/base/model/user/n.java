package com.bytedance.android.live.base.model.user;

/* compiled from: _AuthenticationInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class n implements com.bytedance.android.tools.pbadapter.a.b<AuthenticationInfo> {
    public static AuthenticationInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        AuthenticationInfo authenticationInfo = new AuthenticationInfo();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return authenticationInfo;
            }
            if (b2 == 1) {
                authenticationInfo.verifyContent = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b2 == 2) {
                authenticationInfo.authenticationBadge = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AuthenticationInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
