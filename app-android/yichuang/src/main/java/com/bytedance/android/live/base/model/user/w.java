package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.user.User;
import java.util.ArrayList;

/* compiled from: _User_OwnRoom_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class w implements com.bytedance.android.tools.pbadapter.a.b<User.a> {
    public static User.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        User.a aVar = new User.a();
        aVar.f2264b = new ArrayList();
        aVar.f2263a = new ArrayList();
        aVar.f2265c = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return aVar;
            }
            if (b2 == 1) {
                aVar.f2263a.add(Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar)));
            } else if (b2 == 2) {
                aVar.f2264b.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else if (b2 == 3) {
                aVar.f2265c.add(Integer.valueOf(com.bytedance.android.tools.pbadapter.a.h.b(gVar)));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final User.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
