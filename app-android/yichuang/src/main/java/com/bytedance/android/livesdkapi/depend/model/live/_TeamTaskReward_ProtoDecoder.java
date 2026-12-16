package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TeamTaskReward_ProtoDecoder implements b<TeamTaskReward> {
    public static TeamTaskReward decodeStatic(g gVar) throws Exception {
        TeamTaskReward teamTaskReward = new TeamTaskReward();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return teamTaskReward;
            }
            if (b == 1) {
                teamTaskReward.beginSecond = h.c(gVar);
            } else if (b == 2) {
                teamTaskReward.endSecond = h.c(gVar);
            } else if (b == 3) {
                teamTaskReward.rewardScore = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TeamTaskReward decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
