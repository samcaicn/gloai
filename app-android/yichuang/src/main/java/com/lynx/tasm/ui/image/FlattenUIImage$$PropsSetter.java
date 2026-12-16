package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI$;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FlattenUIImage$$PropsSetter extends LynxFlattenUI$.PropsSetter {
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        FlattenUIImage flattenUIImage = (FlattenUIImage) ZeusTransformUtils.preCheckCast(lynxBaseUI, FlattenUIImage.class, "com.byted.broadcast.lite");
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1937917490:
                if (str.equals("cap-insets-scale")) {
                    c = 0;
                    break;
                }
                break;
            case -1338903714:
                if (str.equals("skip-redirection")) {
                    c = 1;
                    break;
                }
                break;
            case -1138223116:
                if (str.equals("image-config")) {
                    c = 2;
                    break;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    c = 3;
                    break;
                }
                break;
            case -629825370:
                if (str.equals("loop-count")) {
                    c = 4;
                    break;
                }
                break;
            case -602643660:
                if (str.equals("fresco-nine-patch")) {
                    c = 5;
                    break;
                }
                break;
            case -256430480:
                if (str.equals("prefetch-width")) {
                    c = 6;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c = 7;
                    break;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    c = '\b';
                    break;
                }
                break;
            case 207594941:
                if (str.equals("prefetch-height")) {
                    c = '\t';
                    break;
                }
                break;
            case 313009824:
                if (str.equals("local-cache")) {
                    c = '\n';
                    break;
                }
                break;
            case 516005201:
                if (str.equals("cap-insets")) {
                    c = 11;
                    break;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    c = '\f';
                    break;
                }
                break;
            case 681292984:
                if (str.equals("blur-radius")) {
                    c = '\r';
                    break;
                }
                break;
            case 902281110:
                if (str.equals("suspendable")) {
                    c = 14;
                    break;
                }
                break;
            case 1515751784:
                if (str.equals("capInsets")) {
                    c = 15;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                flattenUIImage.setCapInsetsScale(qVar.c(str));
                return;
            case 1:
                flattenUIImage.setSkipRedirection(qVar.a(str, false));
                return;
            case 2:
                flattenUIImage.setImageConfig(qVar.c(str));
                return;
            case 3:
                flattenUIImage.setRepeat(qVar.a(str, false));
                return;
            case 4:
                flattenUIImage.setLoopCount(qVar.a(str, 0));
                return;
            case 5:
                flattenUIImage.setFrescoNinePatch(qVar.a(str, false));
                return;
            case 6:
                flattenUIImage.setPreFetchWidth(qVar.c(str));
                return;
            case 7:
                flattenUIImage.setSource(qVar.c(str));
                return;
            case '\b':
                flattenUIImage.setObjectFit(qVar.c(str));
                return;
            case '\t':
                flattenUIImage.setPreFetchHeight(qVar.c(str));
                return;
            case '\n':
                flattenUIImage.setLocalCache(qVar.b(str) ? null : Boolean.valueOf(qVar.a(str, false)));
                return;
            case 11:
                flattenUIImage.setCapInsetsBackUp(qVar.c(str));
                return;
            case '\f':
                flattenUIImage.setPlaceholder(qVar.c(str));
                return;
            case '\r':
                flattenUIImage.setBlurRadius(qVar.c(str));
                return;
            case 14:
                flattenUIImage.setSuspendable(qVar.f(str));
                return;
            case 15:
                flattenUIImage.setCapInsets(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
