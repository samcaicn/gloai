package com.bytedance.android.livesdk.message.model;

/* compiled from: _RankInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hv implements com.bytedance.android.tools.pbadapter.a.b<RankInfo> {
    public static RankInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankInfo rankInfo = new RankInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankInfo;
            }
            if (b == 1) {
                rankInfo.rankType = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                rankInfo.rank = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
