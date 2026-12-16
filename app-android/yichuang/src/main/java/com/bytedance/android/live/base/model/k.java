package com.bytedance.android.live.base.model;

import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.p;
import java.util.HashMap;

/* compiled from: _FansClubMember_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class k implements com.bytedance.android.tools.pbadapter.a.b<FansClubMember> {
    public static FansClubMember a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        FansClubMember fansClubMember = new FansClubMember();
        fansClubMember.preferData = new HashMap();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return fansClubMember;
            }
            if (b2 == 1) {
                fansClubMember.data = p.a(gVar);
            } else if (b2 == 2) {
                long a3 = gVar.a();
                Integer num = null;
                FansClubData fansClubData = null;
                while (true) {
                    int b3 = gVar.b();
                    if (b3 == -1) {
                        break;
                    }
                    if (b3 == 1) {
                        num = Integer.valueOf(com.bytedance.android.tools.pbadapter.a.h.b(gVar));
                    } else if (b3 == 2) {
                        fansClubData = p.a(gVar);
                    }
                }
                gVar.a(a3);
                if (num == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (fansClubData == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                fansClubMember.preferData.put(num, fansClubData);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final FansClubMember decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
