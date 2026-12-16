package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UIFilterImage$$PropsSetter extends UIImage$$PropsSetter {
    @Override // com.lynx.tasm.ui.image.UIImage$$PropsSetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        UIFilterImage uIFilterImage = (UIFilterImage) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIFilterImage.class, "com.byted.broadcast.lite");
        str.hashCode();
        if (str.equals("drop-shadow")) {
            uIFilterImage.setDropShadow(qVar.c(str));
        } else {
            super.a(lynxBaseUI, str, qVar);
        }
    }
}
