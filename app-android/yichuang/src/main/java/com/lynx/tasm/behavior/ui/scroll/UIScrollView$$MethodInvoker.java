package com.lynx.tasm.behavior.ui.scroll;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIScrollView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<UIScrollView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(UIScrollView uIScrollView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((UIScrollView) ZeusTransformUtils.preCheckCast(uIScrollView, UIScrollView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(UIScrollView uIScrollView, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -402165208:
                if (str.equals("scrollTo")) {
                    c = 0;
                    break;
                }
                break;
            case -398364324:
                if (str.equals("autoScroll")) {
                    c = 1;
                    break;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 2;
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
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
                uIScrollView.scrollTo(readableMap2);
                return;
            case 1:
                uIScrollView.autoScroll(readableMap2);
                return;
            case 2:
                uIScrollView.boundingClientRect(readableMap2, callback2);
                return;
            case 3:
                uIScrollView.takeScreenshot(readableMap2, callback2);
                return;
            case 4:
                uIScrollView.requestUIInfo(readableMap2, callback2);
                return;
            case 5:
                uIScrollView.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
