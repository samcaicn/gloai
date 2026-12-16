package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleUserInfo_ProtoDecoder implements b<BattleUserInfo> {
    public static BattleUserInfo decodeStatic(g gVar) throws Exception {
        BattleUserInfo battleUserInfo = new BattleUserInfo();
        battleUserInfo.tagList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        battleUserInfo.userInfo = _BaseUserInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        battleUserInfo.tagList.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 3:
                        battleUserInfo.battleConsecutiveRecordInfo = _BattleConsecutiveRecordInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        battleUserInfo.grade = _BattleStarActivityGrade_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 5:
                        battleUserInfo.gradeChange = _BattleStarActivityGradeChange_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        battleUserInfo.teamCoachScore = h.d(gVar);
                        break;
                    case 7:
                        battleUserInfo.pkRole = h.b(gVar);
                        break;
                    case 8:
                        battleUserInfo.pkResult = h.b(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return battleUserInfo;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleUserInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
