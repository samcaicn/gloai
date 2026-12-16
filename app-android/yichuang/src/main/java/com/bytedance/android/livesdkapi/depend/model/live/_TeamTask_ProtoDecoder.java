package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TeamTask_ProtoDecoder implements b<TeamTask> {
    public static TeamTask decodeStatic(g gVar) throws Exception {
        TeamTask teamTask = new TeamTask();
        teamTask.teamTaskInfoMap = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return teamTask;
            }
            if (b == 1) {
                teamTask.teamTaskConfig = _TeamTaskConfig_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                long a2 = gVar.a();
                String str = null;
                TeamTaskInfo teamTaskInfo = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        str = h.d(gVar);
                    } else if (b2 == 2) {
                        teamTaskInfo = _TeamTaskInfo_ProtoDecoder.decodeStatic(gVar);
                    }
                }
                gVar.a(a2);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (teamTaskInfo == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                teamTask.teamTaskInfoMap.put(str, teamTaskInfo);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TeamTask decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
