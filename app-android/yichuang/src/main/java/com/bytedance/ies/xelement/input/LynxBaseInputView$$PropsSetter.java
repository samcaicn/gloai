package com.bytedance.ies.xelement.input;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.BuildConfig;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxBaseInputView$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxBaseInputView lynxBaseInputView = (LynxBaseInputView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxBaseInputView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2063037069:
                if (str.equals("compat-number-type")) {
                    c = 0;
                    break;
                }
                break;
            case -1988401764:
                if (str.equals("letter-spacing")) {
                    c = 1;
                    break;
                }
                break;
            case -1730062511:
                if (str.equals("smart-scroll")) {
                    c = 2;
                    break;
                }
                break;
            case -1664091044:
                if (str.equals("placeholder-font-weight")) {
                    c = 3;
                    break;
                }
                break;
            case -1586082113:
                if (str.equals("font-size")) {
                    c = 4;
                    break;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    c = 5;
                    break;
                }
                break;
            case -866730430:
                if (str.equals("readonly")) {
                    c = 6;
                    break;
                }
                break;
            case -525534091:
                if (str.equals("fullscreen-mode")) {
                    c = 7;
                    break;
                }
                break;
            case -445272125:
                if (str.equals("show-soft-input-onfocus")) {
                    c = '\b';
                    break;
                }
                break;
            case -140393755:
                if (str.equals("placeholder-font-size")) {
                    c = '\t';
                    break;
                }
                break;
            case 3575610:
                if (str.equals("type")) {
                    c = '\n';
                    break;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    c = 11;
                    break;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
                    c = '\f';
                    break;
                }
                break;
            case 103960492:
                if (str.equals("keyboard-hide-blur")) {
                    c = '\r';
                    break;
                }
                break;
            case 108532386:
                if (str.equals("font-family")) {
                    c = 14;
                    break;
                }
                break;
            case 111972721:
                if (str.equals("value")) {
                    c = 15;
                    break;
                }
                break;
            case 124732746:
                if (str.equals("maxlength")) {
                    c = 16;
                    break;
                }
                break;
            case 270940796:
                if (str.equals("disabled")) {
                    c = 17;
                    break;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    c = 18;
                    break;
                }
                break;
            case 598800822:
                if (str.equals("font-weight")) {
                    c = 19;
                    break;
                }
                break;
            case 746232421:
                if (str.equals("text-align")) {
                    c = 20;
                    break;
                }
                break;
            case 1101235489:
                if (str.equals("adjust-mode")) {
                    c = 21;
                    break;
                }
                break;
            case 1155760891:
                if (str.equals("bottom-inset")) {
                    c = 22;
                    break;
                }
                break;
            case 1437560563:
                if (str.equals("auto-fit")) {
                    c = 23;
                    break;
                }
                break;
            case 1614704353:
                if (str.equals("auto-fill")) {
                    c = 24;
                    break;
                }
                break;
            case 1782197877:
                if (str.equals("enableAutoFill")) {
                    c = 25;
                    break;
                }
                break;
            case 1901673625:
                if (str.equals("caret-color")) {
                    c = 26;
                    break;
                }
                break;
            case 2018420361:
                if (str.equals("placeholder-color")) {
                    c = 27;
                    break;
                }
                break;
            case 2033358039:
                if (str.equals("placeholder-style")) {
                    c = 28;
                    break;
                }
                break;
            case 2051146279:
                if (str.equals("confirm-type")) {
                    c = 29;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxBaseInputView.setCompatNumberType(qVar.a(str, false));
                return;
            case 1:
                lynxBaseInputView.setLetterSpacing(qVar.a(str, 0.0f));
                return;
            case 2:
                lynxBaseInputView.setSmartScroll(qVar.a(str, true));
                return;
            case 3:
                lynxBaseInputView.setPlaceholderTextWeight(qVar.f(str));
                return;
            case 4:
                lynxBaseInputView.setFontTextSize(qVar.f(str));
                return;
            case 5:
                lynxBaseInputView.setLynxDirection(qVar.a(str, 3));
                return;
            case 6:
                lynxBaseInputView.setIsReadOnly(qVar.a(str, false));
                return;
            case 7:
                lynxBaseInputView.setKeyBoardFullscreenMode(qVar.a(str, true));
                return;
            case '\b':
                lynxBaseInputView.setShowSoftInputOnFocus(qVar.a(str, true));
                return;
            case '\t':
                lynxBaseInputView.setPlaceholderTextSize(qVar.f(str));
                return;
            case '\n':
                lynxBaseInputView.setInputType(qVar.c(str));
                return;
            case 11:
                lynxBaseInputView.setFontColor(qVar.f(str));
                return;
            case '\f':
                lynxBaseInputView.setFocus(qVar.a(str, false));
                return;
            case '\r':
                lynxBaseInputView.setBlurKeyboardHide(qVar.a(str, false));
                return;
            case 14:
                lynxBaseInputView.setFontFamily(qVar.c(str));
                return;
            case 15:
                lynxBaseInputView.setInputValue(qVar.c(str));
                return;
            case 16:
                lynxBaseInputView.setMaxLength(qVar.f(str));
                return;
            case 17:
                lynxBaseInputView.setDisable(qVar.a(str, false));
                return;
            case 18:
                lynxBaseInputView.setPlaceholder(qVar.c(str));
                return;
            case 19:
                lynxBaseInputView.setFontWeight(qVar.a(str, 0));
                return;
            case 20:
                lynxBaseInputView.setTextAlign(qVar.a(str, 0));
                return;
            case 21:
                lynxBaseInputView.setAdjustMode(qVar.c(str));
                return;
            case 22:
                lynxBaseInputView.setBottomInset(qVar.c(str));
                return;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                lynxBaseInputView.setAutoFit(qVar.a(str, true));
                return;
            case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                lynxBaseInputView.setAutoFill(qVar.a(str, false));
                return;
            case 25:
                lynxBaseInputView.setIsAutoFillEnabled(qVar.a(str, false));
                return;
            case 26:
                lynxBaseInputView.setCursorColor(qVar.c(str));
                return;
            case 27:
                lynxBaseInputView.setPlaceholderColor(qVar.f(str));
                return;
            case 28:
                lynxBaseInputView.setPlaceHolderStyle(qVar.e(str));
                return;
            case BuildConfig.SDK_TARGET_VERSION /* 29 */:
                lynxBaseInputView.setConfirmType(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
