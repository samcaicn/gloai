package com.bytedance.android.livesdk.customize.api;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _UserSetting_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements b<UserSetting> {
    public static UserSetting a(g gVar) throws Exception {
        UserSetting userSetting = new UserSetting();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return userSetting;
            }
            if (b == 1) {
                userSetting.allowFollowSyncToHost = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final UserSetting decode(g gVar) throws Exception {
        return a(gVar);
    }
}
