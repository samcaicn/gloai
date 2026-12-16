package com.lynx.tasm.behavior.ui;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxUI$$PropsSetter extends LynxBaseUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1970593579:
                if (str.equals("lynx-test-tag")) {
                    c = 0;
                    break;
                }
                break;
            case -1796753876:
                if (str.equals("pause-transition-name")) {
                    c = 1;
                    break;
                }
                break;
            case -1757493843:
                if (str.equals("transform-order")) {
                    c = 2;
                    break;
                }
                break;
            case -1613231517:
                if (str.equals("resume-transition-name")) {
                    c = 3;
                    break;
                }
                break;
            case -1297725862:
                if (str.equals("layout-animation-create-property")) {
                    c = 4;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 5;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 6;
                    break;
                }
                break;
            case -1091287993:
                if (str.equals("overlap")) {
                    c = 7;
                    break;
                }
                break;
            case -1087342188:
                if (str.equals("shared-element")) {
                    c = '\b';
                    break;
                }
                break;
            case -1013209314:
                if (str.equals("layout-animation-create-delay")) {
                    c = '\t';
                    break;
                }
                break;
            case -412530555:
                if (str.equals("layout-animation-delete-timing-function")) {
                    c = '\n';
                    break;
                }
                break;
            case -397950676:
                if (str.equals("hardware-layer")) {
                    c = 11;
                    break;
                }
                break;
            case -316342365:
                if (str.equals("layout-animation-update-timing-function")) {
                    c = '\f';
                    break;
                }
                break;
            case -49240502:
                if (str.equals("layout-animation-delete-duration")) {
                    c = '\r';
                    break;
                }
                break;
            case 315007413:
                if (str.equals("accessibility-label")) {
                    c = 14;
                    break;
                }
                break;
            case 374052076:
                if (str.equals("layout-animation-update-duration")) {
                    c = 15;
                    break;
                }
                break;
            case 633600340:
                if (str.equals("exit-transition-name")) {
                    c = 16;
                    break;
                }
                break;
            case 805728555:
                if (str.equals("layout-animation-update-delay")) {
                    c = 17;
                    break;
                }
                break;
            case 949630603:
                if (str.equals("layout-animation-delete-property")) {
                    c = 18;
                    break;
                }
                break;
            case 985926797:
                if (str.equals("layout-animation-delete-delay")) {
                    c = 19;
                    break;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    c = 20;
                    break;
                }
                break;
            case 1372923181:
                if (str.equals("layout-animation-update-property")) {
                    c = 21;
                    break;
                }
                break;
            case 1485345550:
                if (str.equals("enter-transition-name")) {
                    c = 22;
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = 23;
                    break;
                }
                break;
            case 1998370329:
                if (str.equals("layout-animation-create-duration")) {
                    c = 24;
                    break;
                }
                break;
            case 2022810070:
                if (str.equals("layout-animation-create-timing-function")) {
                    c = 25;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxUI.setTestID(qVar.c(str));
                return;
            case 1:
                lynxUI.setPauseTransitionName(qVar.d(str));
                return;
            case 2:
                lynxUI.setTransformOrder(qVar.f(str));
                return;
            case 3:
                lynxUI.setResumeTransitionName(qVar.d(str));
                return;
            case 4:
                lynxUI.setLayoutAnimationCreateProperty(qVar.a(str, 0));
                return;
            case 5:
                lynxUI.setFilter(qVar.a(str, 0.0f));
                return;
            case 6:
                lynxUI.setAlpha(qVar.a(str, 1.0f));
                return;
            case 7:
                lynxUI.setOverlap(qVar.f(str));
                return;
            case '\b':
                lynxUI.setShareElement(qVar.c(str));
                return;
            case '\t':
                lynxUI.setLayoutAnimationCreateDelay(qVar.a(str, 0.0d));
                return;
            case '\n':
                lynxUI.setLayoutAnimationDeleteTimingFunc(qVar.d(str));
                return;
            case 11:
                lynxUI.setRenderToHardwareTexture(qVar.a(str, false));
                return;
            case '\f':
                lynxUI.setLayoutAnimationUpdateTimingFunc(qVar.d(str));
                return;
            case '\r':
                lynxUI.setLayoutAnimationDeleteDuration(qVar.a(str, 0.0d));
                return;
            case 14:
                lynxUI.setAccessibilityLabel(qVar.f(str));
                return;
            case 15:
                lynxUI.setLayoutAnimationUpdateDuration(qVar.a(str, 0.0d));
                return;
            case 16:
                lynxUI.setExitTransitionName(qVar.d(str));
                return;
            case 17:
                lynxUI.setLayoutAnimationUpdateDelay(qVar.a(str, 0.0d));
                return;
            case 18:
                lynxUI.setLayoutAnimationDeleteProperty(qVar.a(str, 0));
                return;
            case 19:
                lynxUI.setLayoutAnimationDeleteDelay(qVar.a(str, 0.0d));
                return;
            case 20:
                lynxUI.setTransform(qVar.d(str));
                return;
            case 21:
                lynxUI.setLayoutAnimationUpdateProperty(qVar.a(str, 0));
                return;
            case 22:
                lynxUI.setEnterTransitionName(qVar.d(str));
                return;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                lynxUI.setVisibility(qVar.a(str, 1));
                return;
            case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                lynxUI.setLayoutAnimationCreateDuration(qVar.a(str, 0.0d));
                return;
            case 25:
                lynxUI.setLayoutAnimationCreateTimingFunc(qVar.d(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
