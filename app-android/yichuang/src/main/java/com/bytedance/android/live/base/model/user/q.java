package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import java.util.HashMap;

/* compiled from: _FansClubData_UserBadge_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class q implements com.bytedance.android.tools.pbadapter.a.b<FansClubData.UserBadge> {
    public static FansClubData.UserBadge a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        FansClubData.UserBadge userBadge = new FansClubData.UserBadge();
        userBadge.icons = new HashMap();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return userBadge;
            }
            if (b2 == 1) {
                long a3 = gVar.a();
                Integer num = null;
                ImageModel imageModel = null;
                while (true) {
                    int b3 = gVar.b();
                    if (b3 == -1) {
                        break;
                    }
                    if (b3 == 1) {
                        num = Integer.valueOf(com.bytedance.android.tools.pbadapter.a.h.b(gVar));
                    } else if (b3 == 2) {
                        imageModel = com.bytedance.android.live.base.model.m.a(gVar);
                    }
                }
                gVar.a(a3);
                if (num == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (imageModel == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                userBadge.icons.put(num, imageModel);
            } else if (b2 == 2) {
                userBadge.title = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final FansClubData.UserBadge decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
