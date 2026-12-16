package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BaseTextShadowNode$$PropsSetter extends ShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void a(ShadowNode shadowNode, String str, com.lynx.tasm.behavior.q qVar) {
        BaseTextShadowNode baseTextShadowNode = (BaseTextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2137322088:
                if (str.equals("include-font-padding")) {
                    c = 0;
                    break;
                }
                break;
            case -2125209152:
                if (str.equals("text-shadow")) {
                    c = 1;
                    break;
                }
                break;
            case -2006495646:
                if (str.equals("white-space")) {
                    c = 2;
                    break;
                }
                break;
            case -1988401764:
                if (str.equals("letter-spacing")) {
                    c = 3;
                    break;
                }
                break;
            case -1923578189:
                if (str.equals("font-style")) {
                    c = 4;
                    break;
                }
                break;
            case -1846328470:
                if (str.equals("line-spacing")) {
                    c = 5;
                    break;
                }
                break;
            case -1586082113:
                if (str.equals("font-size")) {
                    c = 6;
                    break;
                }
                break;
            case -1215680224:
                if (str.equals("line-height")) {
                    c = 7;
                    break;
                }
                break;
            case -1080127274:
                if (str.equals("custom-baseline-shift")) {
                    c = '\b';
                    break;
                }
                break;
            case -1004442098:
                if (str.equals("bitmap-gradient")) {
                    c = '\t';
                    break;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    c = '\n';
                    break;
                }
                break;
            case -930515806:
                if (str.equals("text-overflow")) {
                    c = 11;
                    break;
                }
                break;
            case -231573485:
                if (str.equals("enable-font-scaling")) {
                    c = '\f';
                    break;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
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
            case 125536225:
                if (str.equals("use-web-line-height")) {
                    c = 15;
                    break;
                }
                break;
            case 375997564:
                if (str.equals("word-break")) {
                    c = 16;
                    break;
                }
                break;
            case 431477072:
                if (str.equals("text-decoration")) {
                    c = 17;
                    break;
                }
                break;
            case 598800822:
                if (str.equals("font-weight")) {
                    c = 18;
                    break;
                }
                break;
            case 746232421:
                if (str.equals("text-align")) {
                    c = 19;
                    break;
                }
                break;
            case 856877710:
                if (str.equals("text-vertical-align")) {
                    c = 20;
                    break;
                }
                break;
            case 1629007544:
                if (str.equals("text-maxline")) {
                    c = 21;
                    break;
                }
                break;
            case 1889098060:
                if (str.equals("text-indent")) {
                    c = 22;
                    break;
                }
                break;
            case 2104465578:
                if (str.equals("text-maxlength")) {
                    c = 23;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                baseTextShadowNode.setIncludeFontPadding(qVar.a(str, false));
                return;
            case 1:
                baseTextShadowNode.setTextShadow(qVar.d(str));
                return;
            case 2:
                baseTextShadowNode.setWhiteSpace(qVar.a(str, 0));
                return;
            case 3:
                baseTextShadowNode.setLetterSpacing(qVar.a(str, 1.0E21f));
                return;
            case 4:
                baseTextShadowNode.setFontStyle(qVar.a(str, 0));
                return;
            case 5:
                baseTextShadowNode.setLineSpacing(qVar.a(str, 0.0f));
                return;
            case 6:
                baseTextShadowNode.setFontSize(qVar.a(str, 1.0E21f));
                return;
            case 7:
                baseTextShadowNode.setLineHeight(qVar.a(str, 1.0E21f));
                return;
            case '\b':
                baseTextShadowNode.setBaselineShift(qVar.c(str));
                return;
            case '\t':
                baseTextShadowNode.setEnableBitmapGradient(qVar.a(str, false));
                return;
            case '\n':
                baseTextShadowNode.setDirection(qVar.a(str, 0));
                return;
            case 11:
                baseTextShadowNode.setTextOverflow(qVar.a(str, 0));
                return;
            case '\f':
                baseTextShadowNode.setEnableFontScaling(qVar.c(str));
                return;
            case '\r':
                baseTextShadowNode.setColor(qVar.f(str));
                return;
            case 14:
                baseTextShadowNode.setFontFamily(qVar.c(str));
                return;
            case 15:
                baseTextShadowNode.setUseWebLineHeight(qVar.a(str, false));
                return;
            case 16:
                baseTextShadowNode.setWordBreakStrategy(qVar.a(str, 0));
                return;
            case 17:
                baseTextShadowNode.setTextDecoration(qVar.a(str, 0));
                return;
            case 18:
                baseTextShadowNode.setFontWeight(qVar.a(str, 0));
                return;
            case 19:
                baseTextShadowNode.setTextAlign(qVar.a(str, 3));
                return;
            case 20:
                baseTextShadowNode.setTextVerticalAlign(qVar.c(str));
                return;
            case 21:
                baseTextShadowNode.setTextMaxLine(qVar.c(str));
                return;
            case 22:
                baseTextShadowNode.setTextIndent(qVar.d(str));
                return;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                baseTextShadowNode.setTextMaxLength(qVar.c(str));
                return;
            default:
                super.a(shadowNode, str, qVar);
                return;
        }
    }
}
