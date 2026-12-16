package com.bytedance.ies.xelement;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxPullRefreshView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<LynxPullRefreshView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(LynxPullRefreshView lynxPullRefreshView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((LynxPullRefreshView) ZeusTransformUtils.preCheckCast(lynxPullRefreshView, LynxPullRefreshView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(LynxPullRefreshView lynxPullRefreshView, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1890175128:
                if (str.equals("autoStartRefresh")) {
                    c = 0;
                    break;
                }
                break;
            case -1662894322:
                if (str.equals("finishLoadMore")) {
                    c = 1;
                    break;
                }
                break;
            case -828841272:
                if (str.equals("finishRefresh")) {
                    c = 2;
                    break;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 3;
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    c = 4;
                    break;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = 5;
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxPullRefreshView.autoStartRefresh(readableMap2);
                return;
            case 1:
                lynxPullRefreshView.finishLoadMore(readableMap2);
                return;
            case 2:
                lynxPullRefreshView.finishRefresh(readableMap2);
                return;
            case 3:
                lynxPullRefreshView.boundingClientRect(readableMap2, callback2);
                return;
            case 4:
                lynxPullRefreshView.takeScreenshot(readableMap2, callback2);
                return;
            case 5:
                lynxPullRefreshView.requestUIInfo(readableMap2, callback2);
                return;
            case 6:
                lynxPullRefreshView.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
