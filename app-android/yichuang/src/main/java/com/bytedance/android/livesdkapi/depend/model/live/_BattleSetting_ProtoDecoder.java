package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleSetting_ProtoDecoder implements b<BattleSetting> {
    public static BattleSetting decodeStatic(g gVar) throws Exception {
        BattleSetting battleSetting = new BattleSetting();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        battleSetting.battleId = h.c(gVar);
                        break;
                    case 2:
                        battleSetting.startTimeMs = h.c(gVar);
                        break;
                    case 3:
                        battleSetting.duration = (int) h.c(gVar);
                        break;
                    case 4:
                        battleSetting.theme = h.d(gVar);
                        break;
                    case 5:
                        battleSetting.channelId = h.c(gVar);
                        break;
                    case 6:
                        battleSetting.matchType = h.c(gVar);
                        break;
                    case 7:
                        battleSetting.finished = h.c(gVar);
                        break;
                    case 8:
                        battleSetting.bannerUrl = h.d(gVar);
                        break;
                    case 9:
                        battleSetting.mode = h.b(gVar);
                        break;
                    case 10:
                        battleSetting.battleConfig = h.d(gVar);
                        break;
                    case 11:
                        battleSetting.subType = h.c(gVar);
                        break;
                    case 12:
                        battleSetting.notifySchemeUrl = h.d(gVar);
                        break;
                    case 13:
                        battleSetting.hotsoonNotifySchemeUrl = h.d(gVar);
                        break;
                    case 14:
                        battleSetting.titleConfig = _BattleTitleConfig_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 15:
                        battleSetting.punishConfig = _BattleTitleConfig_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 16:
                        battleSetting.punishDuration = h.c(gVar);
                        break;
                    case 17:
                        battleSetting.punishStartTimeMs = h.c(gVar);
                        break;
                    case 18:
                    default:
                        h.f(gVar);
                        break;
                    case 19:
                        battleSetting.punishOptimizeOn = h.a(gVar);
                        break;
                    case 20:
                        battleSetting.bloodDisplayDuration = h.c(gVar);
                        break;
                    case 21:
                        battleSetting.statusDisplayDuration = h.c(gVar);
                        break;
                    case 22:
                        battleSetting.disconnectToastContent = h.d(gVar);
                        break;
                    case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                        battleSetting.needCloseLinkmic = h.a(gVar);
                        break;
                    case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                        battleSetting.displayLastResult = h.a(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return battleSetting;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleSetting decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
