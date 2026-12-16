package com.lynx.tasm.behavior.ui.list;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AbsLynxList$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        AbsLynxList absLynxList = (AbsLynxList) ZeusTransformUtils.preCheckCast(lynxBaseUI, AbsLynxList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1856561977:
                if (str.equals("no-invalidate")) {
                    c = 0;
                    break;
                }
                break;
            case -1571036001:
                if (str.equals("lower-threshold")) {
                    c = 1;
                    break;
                }
                break;
            case -1554128936:
                if (str.equals("column-count")) {
                    c = 2;
                    break;
                }
                break;
            case -1270238455:
                if (str.equals("list-type")) {
                    c = 3;
                    break;
                }
                break;
            case -892259863:
                if (str.equals("sticky")) {
                    c = 4;
                    break;
                }
                break;
            case -592430592:
                if (str.equals("paging-enabled")) {
                    c = 5;
                    break;
                }
                break;
            case -505303290:
                if (str.equals("needs-visible-cells")) {
                    c = 6;
                    break;
                }
                break;
            case -411446853:
                if (str.equals("initial-scroll-index")) {
                    c = 7;
                    break;
                }
                break;
            case -402166408:
                if (str.equals("scroll-x")) {
                    c = '\b';
                    break;
                }
                break;
            case -402166407:
                if (str.equals("scroll-y")) {
                    c = '\t';
                    break;
                }
                break;
            case -169901481:
                if (str.equals("enable-scroll")) {
                    c = '\n';
                    break;
                }
                break;
            case -137292606:
                if (str.equals("upper-threshold-item-count")) {
                    c = 11;
                    break;
                }
                break;
            case 10993126:
                if (str.equals("over-scroll")) {
                    c = '\f';
                    break;
                }
                break;
            case 409686694:
                if (str.equals("list-cross-axis-gap")) {
                    c = '\r';
                    break;
                }
                break;
            case 660290816:
                if (str.equals("upper-threshold")) {
                    c = 14;
                    break;
                }
                break;
            case 693516932:
                if (str.equals("cache-queue-ratio")) {
                    c = 15;
                    break;
                }
                break;
            case 875338749:
                if (str.equals("scroll-event-throttle")) {
                    c = 16;
                    break;
                }
                break;
            case 913884495:
                if (str.equals("list-main-axis-gap")) {
                    c = 17;
                    break;
                }
                break;
            case 1191691203:
                if (str.equals("lower-threshold-item-count")) {
                    c = 18;
                    break;
                }
                break;
            case 1296520439:
                if (str.equals("sticky-offset")) {
                    c = 19;
                    break;
                }
                break;
            case 1367907611:
                if (str.equals("touch-scroll")) {
                    c = 20;
                    break;
                }
                break;
            case 1861761406:
                if (str.equals("scroll-state-change-event-throttle")) {
                    c = 21;
                    break;
                }
                break;
            case 1883148160:
                if (str.equals("update-animation")) {
                    c = 22;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                absLynxList.setNoInvalidate(qVar.a(str, false));
                return;
            case 1:
                absLynxList.setLowerThreshold(qVar.f(str));
                return;
            case 2:
                absLynxList.setColumnCount(qVar.a(str, 1));
                return;
            case 3:
                absLynxList.setListType(qVar.c(str));
                return;
            case 4:
                absLynxList.setEnableSticky(qVar.f(str));
                return;
            case 5:
                absLynxList.setEnablePagerSnap(qVar.f(str));
                return;
            case 6:
                absLynxList.setNeedVisibleCells(qVar.a(str, false));
                return;
            case 7:
                absLynxList.setInitialScrollIndex(qVar.f(str));
                return;
            case '\b':
                absLynxList.setScrollX(qVar.f(str));
                return;
            case '\t':
                absLynxList.setScrollY(qVar.f(str));
                return;
            case '\n':
                absLynxList.setScrollEnable(qVar.f(str));
                return;
            case 11:
                absLynxList.setUpperThresholdItemCount(qVar.f(str));
                return;
            case '\f':
                absLynxList.setOverScroll(qVar.f(str));
                return;
            case '\r':
                absLynxList.setCrossAxisGap(qVar.a(str, 0.0f));
                return;
            case 14:
                absLynxList.setUpperThreshold(qVar.f(str));
                return;
            case 15:
                absLynxList.setCacheQueueRatio(qVar.f(str));
                return;
            case 16:
                absLynxList.setScrollEventThrottle(qVar.f(str));
                return;
            case 17:
                absLynxList.setMainAxisGap(qVar.a(str, 0.0f));
                return;
            case 18:
                absLynxList.setLowerThresholdItemCount(qVar.f(str));
                return;
            case 19:
                absLynxList.setStickyOffset(qVar.f(str));
                return;
            case 20:
                absLynxList.setTouchScroll(qVar.f(str));
                return;
            case 21:
                absLynxList.setScrollStateChangeEventThrottle(qVar.c(str));
                return;
            case 22:
                absLynxList.setUpdateAnimation(qVar.c(str));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
