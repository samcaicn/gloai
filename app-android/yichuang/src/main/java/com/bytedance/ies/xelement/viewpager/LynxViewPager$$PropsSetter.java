package com.bytedance.ies.xelement.viewpager;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxViewPager$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxViewPager lynxViewPager = (LynxViewPager) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2088137419:
                if (str.equals("selected-text-color")) {
                    c = 0;
                    break;
                }
                break;
            case -1951374851:
                if (str.equals("tabbar-background")) {
                    c = 1;
                    break;
                }
                break;
            case -1689248927:
                if (str.equals("tab-padding-top")) {
                    c = 2;
                    break;
                }
                break;
            case -1491502497:
                if (str.equals("tab-height")) {
                    c = 3;
                    break;
                }
                break;
            case -1369575443:
                if (str.equals("tab-indicator-color")) {
                    c = 4;
                    break;
                }
                break;
            case -1351291312:
                if (str.equals("tab-indicator-width")) {
                    c = 5;
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c = 6;
                    break;
                }
                break;
            case -887638045:
                if (str.equals("tab-layout-gravity")) {
                    c = 7;
                    break;
                }
                break;
            case -855908868:
                if (str.equals("unselected-text-color")) {
                    c = '\b';
                    break;
                }
                break;
            case -827357317:
                if (str.equals("tab-padding-left")) {
                    c = '\t';
                    break;
                }
                break;
            case -798067553:
                if (str.equals("tab-padding-bottom")) {
                    c = '\n';
                    break;
                }
                break;
            case 127387944:
                if (str.equals("tab-padding-right")) {
                    c = 11;
                    break;
                }
                break;
            case 182873757:
                if (str.equals("tab-inter-space")) {
                    c = '\f';
                    break;
                }
                break;
            case 210206703:
                if (str.equals("selected-text-size")) {
                    c = '\r';
                    break;
                }
                break;
            case 292087426:
                if (str.equals("border-color")) {
                    c = 14;
                    break;
                }
                break;
            case 310371557:
                if (str.equals("border-width")) {
                    c = 15;
                    break;
                }
                break;
            case 468669252:
                if (str.equals("hide-indicator")) {
                    c = 16;
                    break;
                }
                break;
            case 598588904:
                if (str.equals("border-height")) {
                    c = 17;
                    break;
                }
                break;
            case 626647517:
                if (str.equals("tab-indicator-height")) {
                    c = 18;
                    break;
                }
                break;
            case 630404516:
                if (str.equals("allow-horizontal-gesture")) {
                    c = 19;
                    break;
                }
                break;
            case 790454668:
                if (str.equals("tab-height-rpx")) {
                    c = 20;
                    break;
                }
                break;
            case 909098312:
                if (str.equals("tab-indicator-radius")) {
                    c = 21;
                    break;
                }
                break;
            case 942654657:
                if (str.equals("select-index")) {
                    c = 22;
                    break;
                }
                break;
            case 1095253835:
                if (str.equals("text-bold-mode")) {
                    c = 23;
                    break;
                }
                break;
            case 1219787336:
                if (str.equals("unselected-text-size")) {
                    c = 24;
                    break;
                }
                break;
            case 1581826371:
                if (str.equals("tabbar-drag")) {
                    c = 25;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxViewPager.setSelectedTextColor(qVar.c(str));
                return;
            case 1:
                lynxViewPager.setTabbarBackground(qVar.c(str));
                return;
            case 2:
                lynxViewPager.setTabPaddingTop(qVar.a(str, 0));
                return;
            case 3:
                lynxViewPager.setTabHeight(qVar.a(str, 0.0f));
                return;
            case 4:
                lynxViewPager.setTabIndicatorColor(qVar.c(str));
                return;
            case 5:
                lynxViewPager.setTabIndicatorWidth(qVar.a(str, 0.0f));
                return;
            case 6:
                lynxViewPager.setBackground(qVar.c(str));
                return;
            case 7:
                lynxViewPager.setTablayoutGravity(qVar.c(str));
                return;
            case '\b':
                lynxViewPager.setUnSelectedTextColor(qVar.c(str));
                return;
            case '\t':
                lynxViewPager.setTabPaddingLeft(qVar.a(str, 0));
                return;
            case '\n':
                lynxViewPager.setTabPaddingBottom(qVar.a(str, 0));
                return;
            case 11:
                lynxViewPager.setTabPaddingRight(qVar.a(str, 0));
                return;
            case '\f':
                lynxViewPager.setTabInterspace(qVar.a(str, 0.0f));
                return;
            case '\r':
                lynxViewPager.setSelectedTextSize(qVar.a(str, 0.0f));
                return;
            case 14:
                lynxViewPager.setBorderLineColor(qVar.c(str));
                return;
            case 15:
                lynxViewPager.setBorderWidth(qVar.a(str, 0.0f));
                return;
            case 16:
                lynxViewPager.setIndicatorVisibility(qVar.c(str));
                return;
            case 17:
                lynxViewPager.setBorderHeight(qVar.a(str, 0.0f));
                return;
            case 18:
                lynxViewPager.setTabIndicatorHeight(qVar.a(str, 0.0f));
                return;
            case 19:
                lynxViewPager.setAllowHorizontalGesture(qVar.a(str, false));
                return;
            case 20:
                lynxViewPager.setTabHeightRpx(qVar.a(str, 0.0f));
                return;
            case 21:
                lynxViewPager.setTabIndicatorRadius(qVar.a(str, 0.0f));
                return;
            case 22:
                lynxViewPager.setSelect(qVar.a(str, 0));
                return;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                lynxViewPager.setTextBoldMode(qVar.c(str));
                return;
            case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                lynxViewPager.setUnSelectedTextSize(qVar.a(str, 0.0f));
                return;
            case 25:
                lynxViewPager.setTabBarDragEnable(qVar.a(str, false));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
