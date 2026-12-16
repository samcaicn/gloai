package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.image.AbsUIImage$;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UIImage$$PropsSetter extends AbsUIImage$.PropsSetter {
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        UIImage uIImage = (UIImage) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIImage.class, "com.byted.broadcast.lite");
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
            case -602643660:
                if (str.equals("fresco-nine-patch")) {
                    c = 3;
                    break;
                }
                break;
            case 313009824:
                if (str.equals("local-cache")) {
                    c = 4;
                    break;
                }
                break;
            case 512852970:
                if (str.equals("subsample")) {
                    c = 5;
                    break;
                }
                break;
            case 516005201:
                if (str.equals("cap-insets")) {
                    c = 6;
                    break;
                }
                break;
            case 902281110:
                if (str.equals("suspendable")) {
                    c = 7;
                    break;
                }
                break;
            case 1090746891:
                if (str.equals("fresco-visible")) {
                    c = '\b';
                    break;
                }
                break;
            case 1245269388:
                if (str.equals("fresco-attach")) {
                    c = '\t';
                    break;
                }
                break;
            case 1672916293:
                if (str.equals("fix-fresco-bug")) {
                    c = '\n';
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                uIImage.setCapInsetsScale(qVar.c(str));
                return;
            case 1:
                uIImage.setSkipRedirection(qVar.a(str, false));
                return;
            case 2:
                uIImage.setImageConfig(qVar.c(str));
                return;
            case 3:
                uIImage.setFrescoNinePatch(qVar.a(str, false));
                return;
            case 4:
                uIImage.setLocalCache(qVar.b(str) ? null : Boolean.valueOf(qVar.a(str, false)));
                return;
            case 5:
                uIImage.setSubSample(qVar.c(str));
                return;
            case 6:
                uIImage.setCapInsetsBackUp(qVar.c(str));
                return;
            case 7:
                uIImage.setSuspendable(qVar.f(str));
                return;
            case '\b':
                uIImage.setFrescoVisible(qVar.c(str));
                return;
            case '\t':
                uIImage.setFrescoAttach(qVar.c(str));
                return;
            case '\n':
                uIImage.fixFrescoWebPBug(qVar.a(str, false));
                return;
            case 11:
                uIImage.setVisibility(qVar.a(str, 0));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
