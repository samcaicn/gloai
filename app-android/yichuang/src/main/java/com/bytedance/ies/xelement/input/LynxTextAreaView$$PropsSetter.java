package com.bytedance.ies.xelement.input;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTextAreaView$$PropsSetter extends LynxBaseInputView$$PropsSetter {
    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxTextAreaView lynxTextAreaView = (LynxTextAreaView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxTextAreaView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1550570986:
                if (str.equals("richtype")) {
                    c = 0;
                    break;
                }
                break;
            case -428786256:
                if (str.equals("max-height")) {
                    c = 1;
                    break;
                }
                break;
            case 419784731:
                if (str.equals("maxlines")) {
                    c = 2;
                    break;
                }
                break;
            case 2043213058:
                if (str.equals("min-height")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxTextAreaView.setRichType(qVar.c(str));
                return;
            case 1:
                lynxTextAreaView.setMaxHeight(qVar.c(str));
                return;
            case 2:
                lynxTextAreaView.setMaxLines(qVar.a(str, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME));
                return;
            case 3:
                lynxTextAreaView.setMinHeight(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
