package com.bytedance.ies.xelement.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxLiveView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<LynxLiveView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(LynxLiveView lynxLiveView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((LynxLiveView) ZeusTransformUtils.preCheckCast(lynxLiveView, LynxLiveView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(LynxLiveView lynxLiveView, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 0;
                    break;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    c = 1;
                    break;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    c = 2;
                    break;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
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
                lynxLiveView.boundingClientRect(readableMap2, callback2);
                return;
            case 1:
                lynxLiveView.play(readableMap2);
                return;
            case 2:
                lynxLiveView.stop(readableMap2);
                return;
            case 3:
                lynxLiveView.pause(readableMap2);
                return;
            case 4:
                lynxLiveView.takeScreenshot(readableMap2, callback2);
                return;
            case 5:
                lynxLiveView.requestUIInfo(readableMap2, callback2);
                return;
            case 6:
                lynxLiveView.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
