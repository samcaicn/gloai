package com.lynx.tasm.behavior.ui.list;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIList$$PropsSetter extends AbsLynxList$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        UIList uIList = (UIList) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1035189822:
                if (str.equals("enable-new-exposure-strategy")) {
                    c = 0;
                    break;
                }
                break;
            case 1683042429:
                if (str.equals("android-diffable")) {
                    c = 1;
                    break;
                }
                break;
            case 1816872768:
                if (str.equals("auto-measure")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                uIList.setNewAppear(qVar.a(str, false));
                return;
            case 1:
                uIList.setDiffable(qVar.f(str));
                return;
            case 2:
                uIList.setAutoMeasure(qVar.f(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
