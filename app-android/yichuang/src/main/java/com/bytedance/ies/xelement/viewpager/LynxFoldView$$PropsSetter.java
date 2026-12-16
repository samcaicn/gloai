package com.bytedance.ies.xelement.viewpager;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxFoldView$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxFoldView lynxFoldView = (LynxFoldView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxFoldView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1662739435:
                if (str.equals("compat-container-popup")) {
                    c = 0;
                    break;
                }
                break;
            case -1221994365:
                if (str.equals("scroll-enable")) {
                    c = 1;
                    break;
                }
                break;
            case 1819831630:
                if (str.equals("granularity")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxFoldView.setCompatContainerPopup(qVar.a(str, false));
                return;
            case 1:
                lynxFoldView.setScrollEnable(qVar.a(str, true));
                return;
            case 2:
                lynxFoldView.setGranularity(qVar.a(str, 0.01f));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
