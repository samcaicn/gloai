package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode$;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FrescoInlineImageShadowNode$$PropsSetter extends AbsInlineImageShadowNode$.PropsSetter {
    public void a(ShadowNode shadowNode, String str, q qVar) {
        FrescoInlineImageShadowNode frescoInlineImageShadowNode = (FrescoInlineImageShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, FrescoInlineImageShadowNode.class, "com.byted.broadcast.lite");
        str.hashCode();
        if (str.equals("skip-redirection")) {
            frescoInlineImageShadowNode.setSkipRedirection(qVar.a(str, false));
        } else {
            super.a(shadowNode, str, qVar);
        }
    }
}
