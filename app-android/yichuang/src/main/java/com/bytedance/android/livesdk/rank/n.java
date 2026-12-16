package com.bytedance.android.livesdk.rank;

import java.util.ArrayList;

/* compiled from: _RankEntranceInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class n implements com.bytedance.android.tools.pbadapter.a.b<RankEntranceInfo> {
    public static RankEntranceInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankEntranceInfo rankEntranceInfo = new RankEntranceInfo();
        rankEntranceInfo.rankPages = new ArrayList();
        rankEntranceInfo.rankPagesNoShop = new ArrayList();
        rankEntranceInfo.defaultPages = new ArrayList();
        rankEntranceInfo.defaultPagesNoShop = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        rankEntranceInfo.rankPages.add(q.a(gVar));
                        break;
                    case 2:
                        rankEntranceInfo.hiddenEntrance = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 3:
                        rankEntranceInfo.icon = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 4:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 5:
                        rankEntranceInfo.deltaTime = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        rankEntranceInfo.rankPagesNoShop.add(q.a(gVar));
                        break;
                    case 7:
                        rankEntranceInfo.displayKtv = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 8:
                        rankEntranceInfo.defaultPages.add(q.a(gVar));
                        break;
                    case 9:
                        rankEntranceInfo.defaultPagesNoShop.add(q.a(gVar));
                        break;
                }
            } else {
                gVar.a(a);
                return rankEntranceInfo;
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankEntranceInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
