package com.bytedance.android.livesdk.rank;

/* compiled from: _RankEntranceResponse_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class p implements com.bytedance.android.tools.pbadapter.a.b<RankEntranceResponse> {
    public static RankEntranceResponse a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RankEntranceResponse rankEntranceResponse = new RankEntranceResponse();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankEntranceResponse;
            }
            if (b == 1) {
                rankEntranceResponse.entranceData = n.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    @Override // com.bytedance.android.tools.pbadapter.a.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RankEntranceResponse decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
