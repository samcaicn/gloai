package com.bytedance.ies.xelement.banner;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxSwiperView$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxSwiperView lynxSwiperView = (LynxSwiperView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxSwiperView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1992012396:
                if (str.equals(Api.KEY_DURATION)) {
                    c = 0;
                    break;
                }
                break;
            case -1597449863:
                if (str.equals("start-margin")) {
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
            case -1235498272:
                if (str.equals("end-margin")) {
                    c = 4;
                    break;
                }
                break;
            case -1029251878:
                if (str.equals("indicator-active-color")) {
                    c = 5;
                    break;
                }
                break;
            case -313198140:
                if (str.equals("hardware_texture")) {
                    c = 6;
                    break;
                }
                break;
            case -111166008:
                if (str.equals("next-margin")) {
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
            case 24002884:
                if (str.equals("previous-margin")) {
                    c = '\t';
                    break;
                }
                break;
            case 364166425:
                if (str.equals("touchable")) {
                    c = '\n';
                    break;
                }
                break;
            case 570418373:
                if (str.equals(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)) {
                    c = 11;
                    break;
                }
                break;
            case 914875020:
                if (str.equals("item-width")) {
                    c = '\f';
                    break;
                }
                break;
            case 1126940025:
                if (str.equals("current")) {
                    c = '\r';
                    break;
                }
                break;
            case 1127093697:
                if (str.equals("current-item-id")) {
                    c = 14;
                    break;
                }
                break;
            case 1255595234:
                if (str.equals("hideshadow")) {
                    c = 15;
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c = 16;
                    break;
                }
                break;
            case 1599847372:
                if (str.equals("smooth-scroll")) {
                    c = 17;
                    break;
                }
                break;
            case 1616798838:
                if (str.equals("shadow-color")) {
                    c = 18;
                    break;
                }
                break;
            case 1665556140:
                if (str.equals("page-margin")) {
                    c = 19;
                    break;
                }
                break;
            case 2050488869:
                if (str.equals("indicator-color")) {
                    c = 20;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxSwiperView.setDuration(qVar.a(str, 500));
                return;
            case 1:
                lynxSwiperView.setStartMargin(qVar.f(str));
                return;
            case 2:
                lynxSwiperView.setIndicator(qVar.a(str, false));
                return;
            case 3:
                lynxSwiperView.setCircular(qVar.a(str, false));
                return;
            case 4:
                lynxSwiperView.setEndMargin(qVar.f(str));
                return;
            case 5:
                lynxSwiperView.setIndicatorActiveColor(qVar.c(str));
                return;
            case 6:
                lynxSwiperView.setRenderHardwareTexture(qVar.a(str, false));
                return;
            case 7:
                lynxSwiperView.setNextMargin(qVar.f(str));
                return;
            case '\b':
                lynxSwiperView.setMode(qVar.c(str));
                return;
            case '\t':
                lynxSwiperView.setPreviousMargin(qVar.f(str));
                return;
            case '\n':
                lynxSwiperView.setTouchable(qVar.a(str, false));
                return;
            case 11:
                lynxSwiperView.setInterval(qVar.a(str, 5000));
                return;
            case '\f':
                lynxSwiperView.setItemWidth(qVar.f(str));
                return;
            case '\r':
                lynxSwiperView.setCurrentIndex(qVar.a(str, 0));
                return;
            case 14:
                lynxSwiperView.setCurrentItemId(qVar.c(str));
                return;
            case 15:
                lynxSwiperView.setHideShadow(qVar.a(str, true));
                return;
            case 16:
                lynxSwiperView.setAutoPlay(qVar.a(str, false));
                return;
            case 17:
                lynxSwiperView.setSmoothScroll(qVar.a(str, true));
                return;
            case 18:
                lynxSwiperView.setShadowColor(qVar.c(str));
                return;
            case 19:
                lynxSwiperView.setPageMargin(qVar.f(str));
                return;
            case 20:
                lynxSwiperView.setIndicatorColor(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
