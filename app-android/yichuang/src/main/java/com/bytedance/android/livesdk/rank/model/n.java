package com.bytedance.android.livesdk.rank.model;

import java.util.ArrayList;

/* compiled from: _CurrentRankListResponse_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class n implements com.bytedance.android.tools.pbadapter.a.b<CurrentRankListResponse> {
    public static CurrentRankListResponse a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        CurrentRankListResponse currentRankListResponse = new CurrentRankListResponse();
        currentRankListResponse.ranks = new ArrayList();
        currentRankListResponse.seats = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        currentRankListResponse.ranks.add(m.a(gVar));
                        break;
                    case 2:
                        currentRankListResponse.seats.add(m.a(gVar));
                        break;
                    case 3:
                        currentRankListResponse.selfInfo = q.a(gVar);
                        break;
                    case 4:
                        currentRankListResponse.hasMore = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 5:
                        currentRankListResponse.musicWave = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        currentRankListResponse.total = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        currentRankListResponse.currency = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 9:
                        currentRankListResponse.rulesUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 10:
                        currentRankListResponse.userCountStr = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return currentRankListResponse;
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CurrentRankListResponse decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
