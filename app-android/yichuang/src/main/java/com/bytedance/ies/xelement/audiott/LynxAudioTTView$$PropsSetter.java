package com.bytedance.ies.xelement.audiott;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxAudioTTView$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxAudioTTView lynxAudioTTView = (LynxAudioTTView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxAudioTTView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1426991399:
                if (str.equals("enableasync")) {
                    c = 0;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c = 1;
                    break;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    c = 2;
                    break;
                }
                break;
            case 570418373:
                if (str.equals(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)) {
                    c = 3;
                    break;
                }
                break;
            case 795307910:
                if (str.equals("headers")) {
                    c = 4;
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c = 5;
                    break;
                }
                break;
            case 2096812443:
                if (str.equals("playertype")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxAudioTTView.setEnableAsync(qVar.a(str, false));
                return;
            case 1:
                lynxAudioTTView.setSrc(qVar.c(str));
                return;
            case 2:
                lynxAudioTTView.setLoop(qVar.a(str, false));
                return;
            case 3:
                lynxAudioTTView.setUpdateInterval(qVar.a(str, 0));
                return;
            case 4:
                lynxAudioTTView.setHeaders(qVar.c(str));
                return;
            case 5:
                lynxAudioTTView.isAutoPlay(qVar.a(str, false));
                return;
            case 6:
                lynxAudioTTView.setPlayerType(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
