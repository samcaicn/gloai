package com.bytedance.ies.xelement.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxLiveView$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxLiveView lynxLiveView = (LynxLiveView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxLiveView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1785664369:
                if (str.equals("share-player")) {
                    c = 0;
                    break;
                }
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    c = 1;
                    break;
                }
                break;
            case -1247523363:
                if (str.equals("qualities")) {
                    c = 2;
                    break;
                }
                break;
            case -1195248822:
                if (str.equals("streamData")) {
                    c = 3;
                    break;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    c = 4;
                    break;
                }
                break;
            case -810883302:
                if (str.equals("volume")) {
                    c = 5;
                    break;
                }
                break;
            case 3363353:
                if (str.equals("mute")) {
                    c = 6;
                    break;
                }
                break;
            case 1379844941:
                if (str.equals("room-id")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxLiveView.setSharePlayer(qVar.b(str) ? null : Boolean.valueOf(qVar.a(str, false)));
                return;
            case 1:
                lynxLiveView.setObjectfit(qVar.c(str));
                return;
            case 2:
                lynxLiveView.setQualities(qVar.c(str));
                return;
            case 3:
                lynxLiveView.setStreamData(qVar.c(str));
                return;
            case 4:
                lynxLiveView.setPoster(qVar.c(str));
                return;
            case 5:
                lynxLiveView.setVolume(qVar.a(str, 0.0f));
                return;
            case 6:
                lynxLiveView.setMute(qVar.b(str) ? null : Boolean.valueOf(qVar.a(str, false)));
                return;
            case 7:
                lynxLiveView.setRoomId(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
