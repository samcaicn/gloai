package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TeamTaskConfig_ProtoDecoder implements b<TeamTaskConfig> {
    public static TeamTaskConfig decodeStatic(g gVar) throws Exception {
        TeamTaskConfig teamTaskConfig = new TeamTaskConfig();
        teamTaskConfig.teamTaskPeriodConfig = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return teamTaskConfig;
            }
            if (b == 1) {
                long a2 = gVar.a();
                Long l = null;
                TeamTaskPeriodConfig teamTaskPeriodConfig = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        l = Long.valueOf(h.c(gVar));
                    } else if (b2 == 2) {
                        teamTaskPeriodConfig = _TeamTaskPeriodConfig_ProtoDecoder.decodeStatic(gVar);
                    }
                }
                gVar.a(a2);
                if (l == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (teamTaskPeriodConfig == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                teamTaskConfig.teamTaskPeriodConfig.put(l, teamTaskPeriodConfig);
            } else if (b == 2) {
                teamTaskConfig.rewardBuffMultiple = h.c(gVar);
            } else if (b == 3) {
                teamTaskConfig.taskType = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TeamTaskConfig decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
