package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TeamTaskInfo_ProtoDecoder implements b<TeamTaskInfo> {
    public static TeamTaskInfo decodeStatic(g gVar) throws Exception {
        TeamTaskInfo teamTaskInfo = new TeamTaskInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        teamTaskInfo.targetUserCount = h.c(gVar);
                        break;
                    case 2:
                        teamTaskInfo.finishUserCount = h.c(gVar);
                        break;
                    case 3:
                        teamTaskInfo.teamTaskResult = h.b(gVar);
                        break;
                    case 4:
                        teamTaskInfo.teamTaskReward = _TeamTaskReward_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 5:
                        teamTaskInfo.ratio = h.c(gVar);
                        break;
                    case 6:
                        teamTaskInfo.role = h.b(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return teamTaskInfo;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TeamTaskInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
