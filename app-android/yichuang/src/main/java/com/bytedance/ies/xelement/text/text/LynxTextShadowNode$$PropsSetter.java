package com.bytedance.ies.xelement.text.text;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTextShadowNode$$PropsSetter extends TextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, q qVar) {
        LynxTextShadowNode lynxTextShadowNode = (LynxTextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, LynxTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1550570986:
                if (str.equals("richtype")) {
                    c = 0;
                    break;
                }
                break;
            case 125841635:
                if (str.equals("ellipsize-mode")) {
                    c = 1;
                    break;
                }
                break;
            case 1629007544:
                if (str.equals("text-maxline")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxTextShadowNode.setRichType(qVar.c(str));
                return;
            case 1:
                lynxTextShadowNode.setEllipsizeMode(qVar.c(str));
                return;
            case 2:
                lynxTextShadowNode.setTextMaxLine(qVar.c(str));
                return;
            default:
                super.a(shadowNode, str, qVar);
                return;
        }
    }
}
