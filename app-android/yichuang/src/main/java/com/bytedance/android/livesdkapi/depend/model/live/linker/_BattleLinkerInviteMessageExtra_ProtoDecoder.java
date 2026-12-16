package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdkapi.depend.model.live._BattleRivalTag_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._Room_ProtoDecoder;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleLinkerInviteMessageExtra_ProtoDecoder implements b<BattleLinkerInviteMessageExtra> {
    public static BattleLinkerInviteMessageExtra decodeStatic(g gVar) throws Exception {
        BattleLinkerInviteMessageExtra battleLinkerInviteMessageExtra = new BattleLinkerInviteMessageExtra();
        battleLinkerInviteMessageExtra.tagList = new ArrayList();
        battleLinkerInviteMessageExtra.userTags = new ArrayList();
        battleLinkerInviteMessageExtra.roomTags = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        battleLinkerInviteMessageExtra.matchType = (int) h.c(gVar);
                        break;
                    case 2:
                        battleLinkerInviteMessageExtra.tips = h.d(gVar);
                        break;
                    case 3:
                        battleLinkerInviteMessageExtra.inviteType = (int) h.c(gVar);
                        break;
                    case 4:
                        battleLinkerInviteMessageExtra.subType = (int) h.c(gVar);
                        break;
                    case 5:
                        battleLinkerInviteMessageExtra.scene = (int) h.c(gVar);
                        break;
                    case 6:
                        battleLinkerInviteMessageExtra.theme = h.d(gVar);
                        break;
                    case 7:
                        battleLinkerInviteMessageExtra.duration = (int) h.c(gVar);
                        break;
                    case 8:
                        battleLinkerInviteMessageExtra.extra = _InviterRivalExtra_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 9:
                        battleLinkerInviteMessageExtra.tagList.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 10:
                        battleLinkerInviteMessageExtra.inviteRoom = _Room_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 11:
                        battleLinkerInviteMessageExtra.previewLiveStream = h.a(gVar);
                        break;
                    case 12:
                        battleLinkerInviteMessageExtra.roomTags.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 13:
                        battleLinkerInviteMessageExtra.userTags.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 14:
                        battleLinkerInviteMessageExtra.recommendReason = h.d(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return battleLinkerInviteMessageExtra;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleLinkerInviteMessageExtra decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
