package com.lynx.tasm.behavior.ui.image;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AbsUIImage$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        AbsUIImage absUIImage = (AbsUIImage) ZeusTransformUtils.preCheckCast(lynxBaseUI, AbsUIImage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1937917490:
                if (str.equals("cap-insets-scale")) {
                    c = 0;
                    break;
                }
                break;
            case -1249491252:
                if (str.equals("cover-start")) {
                    c = 1;
                    break;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    c = 2;
                    break;
                }
                break;
            case -629825370:
                if (str.equals("loop-count")) {
                    c = 3;
                    break;
                }
                break;
            case -256430480:
                if (str.equals("prefetch-width")) {
                    c = 4;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c = 5;
                    break;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    c = 6;
                    break;
                }
                break;
            case 207594941:
                if (str.equals("prefetch-height")) {
                    c = 7;
                    break;
                }
                break;
            case 516005201:
                if (str.equals("cap-insets")) {
                    c = '\b';
                    break;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    c = '\t';
                    break;
                }
                break;
            case 681292984:
                if (str.equals("blur-radius")) {
                    c = '\n';
                    break;
                }
                break;
            case 1198809474:
                if (str.equals("disable-default-placeholder")) {
                    c = 11;
                    break;
                }
                break;
            case 1515751784:
                if (str.equals("capInsets")) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                absUIImage.setCapInsetsScale(qVar.c(str));
                return;
            case 1:
                absUIImage.setCoverStart(qVar.a(str, false));
                return;
            case 2:
                absUIImage.setRepeat(qVar.a(str, false));
                return;
            case 3:
                absUIImage.setLoopCount(qVar.a(str, 0));
                return;
            case 4:
                absUIImage.setPreFetchWidth(qVar.c(str));
                return;
            case 5:
                absUIImage.setSource(qVar.c(str));
                return;
            case 6:
                absUIImage.setObjectFit(qVar.c(str));
                return;
            case 7:
                absUIImage.setPreFetchHeight(qVar.c(str));
                return;
            case '\b':
                absUIImage.setCapInsetsBackUp(qVar.c(str));
                return;
            case '\t':
                absUIImage.setPlaceholder(qVar.c(str));
                return;
            case '\n':
                absUIImage.setBlurRadius(qVar.c(str));
                return;
            case 11:
                absUIImage.setDisableDefaultPlaceholder(qVar.a(str, false));
                return;
            case '\f':
                absUIImage.setCapInsets(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
