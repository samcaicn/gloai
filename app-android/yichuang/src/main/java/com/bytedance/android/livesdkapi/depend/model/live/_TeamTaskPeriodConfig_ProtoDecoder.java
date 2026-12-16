package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TeamTaskPeriodConfig_ProtoDecoder implements b<TeamTaskPeriodConfig> {
    public static TeamTaskPeriodConfig decodeStatic(g gVar) throws Exception {
        TeamTaskPeriodConfig teamTaskPeriodConfig = new TeamTaskPeriodConfig();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return teamTaskPeriodConfig;
            }
            if (b == 1) {
                teamTaskPeriodConfig.beginSecond = h.c(gVar);
            } else if (b == 2) {
                teamTaskPeriodConfig.endSecond = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TeamTaskPeriodConfig decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
