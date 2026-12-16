package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextShadowNode$$PropsSetter extends BaseTextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, com.lynx.tasm.behavior.q qVar) {
        TextShadowNode textShadowNode = (TextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, TextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        if (str.equals("tail-color-convert")) {
            textShadowNode.setEnableTailColorConvert(qVar.a(str, false));
        } else if (str.equals("line-height")) {
            textShadowNode.setLineHeight(qVar.a(str, 1.0E21f));
        } else {
            super.a(shadowNode, str, qVar);
        }
    }
}
