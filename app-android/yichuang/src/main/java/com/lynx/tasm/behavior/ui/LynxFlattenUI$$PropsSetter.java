package com.lynx.tasm.behavior.ui;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxFlattenUI$$PropsSetter extends LynxBaseUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxFlattenUI lynxFlattenUI = (LynxFlattenUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxFlattenUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        if (str.equals("opacity")) {
            lynxFlattenUI.setAlpha(qVar.a(str, 1.0f));
        } else if (str.equals("transform")) {
            lynxFlattenUI.setTransform(qVar.d(str));
        } else {
            super.a(lynxBaseUI, str, qVar);
        }
    }
}
