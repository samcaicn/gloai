package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AbsInlineImageShadowNode$$PropsSetter extends BaseTextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, com.lynx.tasm.behavior.q qVar) {
        AbsInlineImageShadowNode absInlineImageShadowNode = (AbsInlineImageShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, AbsInlineImageShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 114148:
                if (str.equals("src")) {
                    c = 0;
                    break;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    c = 1;
                    break;
                }
                break;
            case 605322756:
                if (str.equals("background-color")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                absInlineImageShadowNode.setSource(qVar.c(str));
                return;
            case 1:
                absInlineImageShadowNode.setMode(qVar.c(str));
                return;
            case 2:
                absInlineImageShadowNode.setBackgroundColor(qVar.a(str, 0));
                return;
            default:
                super.a(shadowNode, str, qVar);
                return;
        }
    }
}
