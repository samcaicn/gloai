package com.lynx.tasm.behavior.ui.list;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIList$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<UIList> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(UIList uIList, String str, ReadableMap readableMap, Callback callback) {
        invoke2((UIList) ZeusTransformUtils.preCheckCast(uIList, UIList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(UIList uIList, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -980170895:
                if (str.equals("scrollToPosition")) {
                    c = 0;
                    break;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 1;
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    c = 2;
                    break;
                }
                break;
            case 1363070069:
                if (str.equals("getVisibleCells")) {
                    c = 3;
                    break;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = 4;
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                uIList.scrollToPosition(readableMap2, callback2);
                return;
            case 1:
                uIList.boundingClientRect(readableMap2, callback2);
                return;
            case 2:
                uIList.takeScreenshot(readableMap2, callback2);
                return;
            case 3:
                uIList.getVisibleCells(callback2);
                return;
            case 4:
                uIList.requestUIInfo(readableMap2, callback2);
                return;
            case 5:
                uIList.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
