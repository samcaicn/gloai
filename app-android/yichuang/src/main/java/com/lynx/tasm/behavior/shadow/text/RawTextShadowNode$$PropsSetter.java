package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RawTextShadowNode$$PropsSetter extends ShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, com.lynx.tasm.behavior.q qVar) {
        RawTextShadowNode rawTextShadowNode = (RawTextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, RawTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        if (str.equals("pseudo")) {
            rawTextShadowNode.setPsuedo(qVar.a(str, false));
        } else if (str.equals(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)) {
            rawTextShadowNode.setText(qVar.f(str));
        } else {
            super.a(shadowNode, str, qVar);
        }
    }
}
