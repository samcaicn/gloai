package com.bytedance.ies.xelement.viewpager;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTabBarView$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxTabBarView lynxTabBarView = (LynxTabBarView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxTabBarView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1491502497:
                if (str.equals("tab-height")) {
                    c = 0;
                    break;
                }
                break;
            case -1369575443:
                if (str.equals("tab-indicator-color")) {
                    c = 1;
                    break;
                }
                break;
            case -1351291312:
                if (str.equals("tab-indicator-width")) {
                    c = 2;
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c = 3;
                    break;
                }
                break;
            case -904864243:
                if (str.equals("android-force-bind-change-event")) {
                    c = 4;
                    break;
                }
                break;
            case -887638045:
                if (str.equals("tab-layout-gravity")) {
                    c = 5;
                    break;
                }
                break;
            case -827357317:
                if (str.equals("tab-padding-left")) {
                    c = 6;
                    break;
                }
                break;
            case 127387944:
                if (str.equals("tab-padding-right")) {
                    c = 7;
                    break;
                }
                break;
            case 182873757:
                if (str.equals("tab-inter-space")) {
                    c = '\b';
                    break;
                }
                break;
            case 195239007:
                if (str.equals("tab-indicator-top")) {
                    c = '\t';
                    break;
                }
                break;
            case 292087426:
                if (str.equals("border-color")) {
                    c = '\n';
                    break;
                }
                break;
            case 310371557:
                if (str.equals("border-width")) {
                    c = 11;
                    break;
                }
                break;
            case 598588904:
                if (str.equals("border-height")) {
                    c = '\f';
                    break;
                }
                break;
            case 626647517:
                if (str.equals("tab-indicator-height")) {
                    c = '\r';
                    break;
                }
                break;
            case 790454668:
                if (str.equals("tab-height-rpx")) {
                    c = 14;
                    break;
                }
                break;
            case 909098312:
                if (str.equals("tab-indicator-radius")) {
                    c = 15;
                    break;
                }
                break;
            case 1027794903:
                if (str.equals("disable-attach-event")) {
                    c = 16;
                    break;
                }
                break;
            case 1823781940:
                if (str.equals("border-top")) {
                    c = 17;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxTabBarView.setTabHeight(qVar.a(str, 0.0f));
                return;
            case 1:
                lynxTabBarView.setTabIndicatorColor(qVar.c(str));
                return;
            case 2:
                lynxTabBarView.setTabIndicatorWidth(qVar.a(str, 0.0f));
                return;
            case 3:
                lynxTabBarView.setBackground(qVar.c(str));
                return;
            case 4:
                lynxTabBarView.setOriginChangeEvent(qVar.a(str, false));
                return;
            case 5:
                lynxTabBarView.setTablayoutGravity(qVar.c(str));
                return;
            case 6:
                lynxTabBarView.setTabPaddingLeft(qVar.a(str, 0));
                return;
            case 7:
                lynxTabBarView.setTabPaddingRight(qVar.a(str, 0));
                return;
            case '\b':
                lynxTabBarView.setTabInterspace(qVar.a(str, 0.0f));
                return;
            case '\t':
                lynxTabBarView.set(qVar.a(str, 0.0f));
                return;
            case '\n':
                lynxTabBarView.setBorderLineColor(qVar.c(str));
                return;
            case 11:
                lynxTabBarView.setBorderWidth(qVar.a(str, 0.0f));
                return;
            case '\f':
                lynxTabBarView.setBorderHeight(qVar.a(str, 0.0f));
                return;
            case '\r':
                lynxTabBarView.setTabIndicatorHeight(qVar.a(str, 0.0f));
                return;
            case 14:
                lynxTabBarView.setTabHeightRpx(qVar.a(str, 0.0f));
                return;
            case 15:
                lynxTabBarView.setTabIndicatorRadius(qVar.a(str, 0.0f));
                return;
            case 16:
                lynxTabBarView.setDisableAttachEvent(qVar.a(str, true));
                return;
            case 17:
                lynxTabBarView.setBorderTop(qVar.a(str, 0.0f));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
