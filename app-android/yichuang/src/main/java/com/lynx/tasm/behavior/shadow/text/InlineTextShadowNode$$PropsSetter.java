package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class InlineTextShadowNode$$PropsSetter extends BaseTextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, com.lynx.tasm.behavior.q qVar) {
        InlineTextShadowNode inlineTextShadowNode = (InlineTextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, InlineTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        if (str.equals("background-color")) {
            inlineTextShadowNode.setBackgroundColor(qVar.a(str, 0));
        } else {
            super.a(shadowNode, str, qVar);
        }
    }
}
