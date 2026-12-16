package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleSettingInRoom_ProtoDecoder implements b<BattleSettingInRoom> {
    public static BattleSettingInRoom decodeStatic(g gVar) throws Exception {
        BattleSettingInRoom battleSettingInRoom = new BattleSettingInRoom();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        battleSettingInRoom.channelId = h.c(gVar);
                        break;
                    case 2:
                        battleSettingInRoom.duration = (int) h.c(gVar);
                        break;
                    case 3:
                    default:
                        h.f(gVar);
                        break;
                    case 4:
                        battleSettingInRoom.startTimeMs = h.c(gVar);
                        break;
                    case 5:
                        battleSettingInRoom.theme = h.d(gVar);
                        break;
                    case 6:
                        battleSettingInRoom.finished = h.c(gVar);
                        break;
                    case 7:
                        battleSettingInRoom.battleId = h.c(gVar);
                        break;
                    case 8:
                        battleSettingInRoom.matchType = h.c(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return battleSettingInRoom;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleSettingInRoom decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
