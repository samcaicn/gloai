package com.bytedance.ies.xelement.text.inlinetext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxInlineTextShadowNode$$PropsSetter extends InlineTextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, q qVar) {
        LynxInlineTextShadowNode lynxInlineTextShadowNode = (LynxInlineTextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, LynxInlineTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        if (str.equals("no-trim")) {
            lynxInlineTextShadowNode.setNoTrim(qVar.a(str, true));
        } else {
            super.a(shadowNode, str, qVar);
        }
    }
}
