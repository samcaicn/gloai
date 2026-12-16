package com.bytedance.android.livesdk.rank;

import java.util.ArrayList;

/* compiled from: _RankEntranceSingleInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class q implements com.bytedance.android.tools.pbadapter.a.b<RankEntranceSingleInfo> {
    public static RankEntranceSingleInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankEntranceSingleInfo rankEntranceSingleInfo = new RankEntranceSingleInfo();
        rankEntranceSingleInfo.pages = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankEntranceSingleInfo;
            }
            if (b == 1) {
                rankEntranceSingleInfo.pages.add(o.a(gVar));
            } else if (b == 2) {
                rankEntranceSingleInfo.icon = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 3) {
                rankEntranceSingleInfo.position = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankEntranceSingleInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
