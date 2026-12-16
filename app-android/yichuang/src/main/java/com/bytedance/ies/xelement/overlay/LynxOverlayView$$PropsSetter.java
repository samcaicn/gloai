package com.bytedance.ies.xelement.overlay;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxOverlayView$$PropsSetter extends UIGroup$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxOverlayView lynxOverlayView = (LynxOverlayView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxOverlayView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1987814405:
                if (str.equals("always-show")) {
                    c = 0;
                    break;
                }
                break;
            case -1952821320:
                if (str.equals("overlay-id")) {
                    c = 1;
                    break;
                }
                break;
            case -1389050563:
                if (str.equals("events-pass-through")) {
                    c = 2;
                    break;
                }
                break;
            case -939362323:
                if (str.equals("cut-out-mode")) {
                    c = 3;
                    break;
                }
                break;
            case -243354428:
                if (str.equals("status-bar-translucent")) {
                    c = 4;
                    break;
                }
                break;
            case 272778088:
                if (str.equals("status-bar-translucent-style")) {
                    c = 5;
                    break;
                }
                break;
            case 466743410:
                if (str.equals("visible")) {
                    c = 6;
                    break;
                }
                break;
            case 1011660130:
                if (str.equals("compat-bounding-rect")) {
                    c = 7;
                    break;
                }
                break;
            case 1860950378:
                if (str.equals("full-screen")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxOverlayView.setAlwaysShow(qVar.a(str, false));
                return;
            case 1:
                lynxOverlayView.setOverlayId(qVar.c(str));
                return;
            case 2:
                lynxOverlayView.setEventsPassThrough(qVar.f(str));
                return;
            case 3:
                lynxOverlayView.setCutOutMode(qVar.a(str, false));
                return;
            case 4:
                lynxOverlayView.setStatusBarTranslucent(qVar.f(str));
                return;
            case 5:
                lynxOverlayView.setStatusBarTranslucentStyle(qVar.c(str));
                return;
            case 6:
                lynxOverlayView.setVisible(qVar.f(str));
                return;
            case 7:
                lynxOverlayView.setShouldOffsetBoundingRect(qVar.b(str) ? null : Boolean.valueOf(qVar.a(str, false)));
                return;
            case '\b':
                lynxOverlayView.setFullScreen(qVar.a(str, false));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
