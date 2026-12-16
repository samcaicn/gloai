package com.bytedance.ies.xelement;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxScrollView$$PropsSetter extends AbsLynxUIScroll$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxScrollView lynxScrollView = (LynxScrollView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxScrollView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1826701651:
                if (str.equals("scroll-to-id")) {
                    c = 0;
                    break;
                }
                break;
            case -1383205240:
                if (str.equals("bounce")) {
                    c = 1;
                    break;
                }
                break;
            case -1138034670:
                if (str.equals("enable-load-more")) {
                    c = 2;
                    break;
                }
                break;
            case 363559068:
                if (str.equals("layout-direction")) {
                    c = 3;
                    break;
                }
                break;
            case 561570840:
                if (str.equals("overflow-text")) {
                    c = 4;
                    break;
                }
                break;
            case 1448017537:
                if (str.equals("page-enable")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxScrollView.scrollToId(qVar.c(str));
                return;
            case 1:
                lynxScrollView.setBounces(qVar.a(str, false));
                return;
            case 2:
                lynxScrollView.enableLoadMore(qVar.a(str, true));
                return;
            case 3:
                lynxScrollView.setLayoutDirection(qVar.c(str));
                return;
            case 4:
                lynxScrollView.overflowText(qVar.c(str));
                return;
            case 5:
                lynxScrollView.setPageEnable(qVar.a(str, false));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
