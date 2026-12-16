package com.lynx.tasm.behavior.ui.swiper;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class XSwiperUI$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        XSwiperUI xSwiperUI = (XSwiperUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, XSwiperUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1992012396:
                if (str.equals(Api.KEY_DURATION)) {
                    c = 0;
                    break;
                }
                break;
            case -1811312718:
                if (str.equals("continuous-switch")) {
                    c = 1;
                    break;
                }
                break;
            case -1596393144:
                if (str.equals("indicator-dots")) {
                    c = 2;
                    break;
                }
                break;
            case -1498085729:
                if (str.equals("circular")) {
                    c = 3;
                    break;
                }
                break;
            case -1439500848:
                if (str.equals("orientation")) {
                    c = 4;
                    break;
                }
                break;
            case -1363870918:
                if (str.equals("min-x-scale")) {
                    c = 5;
                    break;
                }
                break;
            case -1029251878:
                if (str.equals("indicator-active-color")) {
                    c = 6;
                    break;
                }
                break;
            case -686438324:
                if (str.equals("max-x-scale")) {
                    c = 7;
                    break;
                }
                break;
            case -476367237:
                if (str.equals("min-y-scale")) {
                    c = '\b';
                    break;
                }
                break;
            case -111166008:
                if (str.equals("next-margin")) {
                    c = '\t';
                    break;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    c = '\n';
                    break;
                }
                break;
            case 24002884:
                if (str.equals("previous-margin")) {
                    c = 11;
                    break;
                }
                break;
            case 201065357:
                if (str.equals("max-y-scale")) {
                    c = '\f';
                    break;
                }
                break;
            case 364166425:
                if (str.equals("touchable")) {
                    c = '\r';
                    break;
                }
                break;
            case 570418373:
                if (str.equals(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)) {
                    c = 14;
                    break;
                }
                break;
            case 1013897100:
                if (str.equals("force-can-scroll")) {
                    c = 15;
                    break;
                }
                break;
            case 1090700700:
                if (str.equals("norm-translation-factor")) {
                    c = 16;
                    break;
                }
                break;
            case 1126940025:
                if (str.equals("current")) {
                    c = 17;
                    break;
                }
                break;
            case 1127093697:
                if (str.equals("current-item-id")) {
                    c = 18;
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c = 19;
                    break;
                }
                break;
            case 1599847372:
                if (str.equals("smooth-scroll")) {
                    c = 20;
                    break;
                }
                break;
            case 1665556140:
                if (str.equals("page-margin")) {
                    c = 21;
                    break;
                }
                break;
            case 1696908181:
                if (str.equals("finish-reset")) {
                    c = 22;
                    break;
                }
                break;
            case 2050488869:
                if (str.equals("indicator-color")) {
                    c = 23;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                xSwiperUI.setDuration(qVar.a(str, 500));
                return;
            case 1:
                xSwiperUI.setContinuousSwitch(qVar.a(str, false));
                return;
            case 2:
                xSwiperUI.setIndicator(qVar.a(str, false));
                return;
            case 3:
                xSwiperUI.setCircular(qVar.a(str, false));
                return;
            case 4:
                xSwiperUI.setOrientation(qVar.c(str));
                return;
            case 5:
                xSwiperUI.setMinXScale(qVar.a(str, 0.0d));
                return;
            case 6:
                xSwiperUI.setIndicatorActiveColor(qVar.c(str));
                return;
            case 7:
                xSwiperUI.setMaxXScale(qVar.a(str, 0.0d));
                return;
            case '\b':
                xSwiperUI.setMinYScale(qVar.a(str, 0.0d));
                return;
            case '\t':
                xSwiperUI.setNextMargin(qVar.f(str));
                return;
            case '\n':
                xSwiperUI.setMode(qVar.c(str));
                return;
            case 11:
                xSwiperUI.setPreviousMargin(qVar.f(str));
                return;
            case '\f':
                xSwiperUI.setMaxYScale(qVar.a(str, 0.0d));
                return;
            case '\r':
                xSwiperUI.setTouchable(qVar.a(str, false));
                return;
            case 14:
                xSwiperUI.setInterval(qVar.a(str, 5000));
                return;
            case 15:
                xSwiperUI.setForceCanScroll(qVar.a(str, false));
                return;
            case 16:
                xSwiperUI.setNormalTranslationFactor(qVar.a(str, 0.0d));
                return;
            case 17:
                xSwiperUI.setCurrentIndex(qVar.a(str, 0));
                return;
            case 18:
                xSwiperUI.setCurrentItemId(qVar.c(str));
                return;
            case 19:
                xSwiperUI.setAutoPlay(qVar.a(str, false));
                return;
            case 20:
                xSwiperUI.setSmoothScroll(qVar.a(str, true));
                return;
            case 21:
                xSwiperUI.setPageMargin(qVar.f(str));
                return;
            case 22:
                xSwiperUI.setFinishReset(qVar.a(str, false));
                return;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                xSwiperUI.setIndicatorColor(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
