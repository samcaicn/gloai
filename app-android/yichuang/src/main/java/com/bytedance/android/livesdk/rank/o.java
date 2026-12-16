package com.bytedance.android.livesdk.rank;

/* compiled from: _RankEntrancePage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class o implements com.bytedance.android.tools.pbadapter.a.b<RankEntrancePage> {
    public static RankEntrancePage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankEntrancePage rankEntrancePage = new RankEntrancePage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankEntrancePage;
            }
            if (b == 1) {
                rankEntrancePage.rankType = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                rankEntrancePage.content = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                rankEntrancePage.contentType = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankEntrancePage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
