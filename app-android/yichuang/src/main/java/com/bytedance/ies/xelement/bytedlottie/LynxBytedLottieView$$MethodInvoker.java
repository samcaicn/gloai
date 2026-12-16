package com.bytedance.ies.xelement.bytedlottie;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxBytedLottieView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<LynxBytedLottieView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(LynxBytedLottieView lynxBytedLottieView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((LynxBytedLottieView) ZeusTransformUtils.preCheckCast(lynxBytedLottieView, LynxBytedLottieView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(LynxBytedLottieView lynxBytedLottieView, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1998037676:
                if (str.equals("isAnimating")) {
                    c = 0;
                    break;
                }
                break;
            case -934426579:
                if (str.equals("resume")) {
                    c = 1;
                    break;
                }
                break;
            case -929558362:
                if (str.equals("listenAnimationUpdate")) {
                    c = 2;
                    break;
                }
                break;
            case -407658560:
                if (str.equals("unsubscribeUpdateEvent")) {
                    c = 3;
                    break;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 4;
                    break;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    c = 5;
                    break;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    c = 6;
                    break;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    c = 7;
                    break;
                }
                break;
            case 47962023:
                if (str.equals("subscribeUpdateEvent")) {
                    c = '\b';
                    break;
                }
                break;
            case 85887754:
                if (str.equals("getDuration")) {
                    c = '\t';
                    break;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    c = '\n';
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    c = 11;
                    break;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = '\f';
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxBytedLottieView.isAnimating(readableMap2, callback2);
                return;
            case 1:
                lynxBytedLottieView.resume(readableMap2, callback2);
                return;
            case 2:
                lynxBytedLottieView.listenAnimationUpdate(readableMap2, callback2);
                return;
            case 3:
                lynxBytedLottieView.unsubscribeUpdateEvent(readableMap2, callback2);
                return;
            case 4:
                lynxBytedLottieView.boundingClientRect(readableMap2, callback2);
                return;
            case 5:
                lynxBytedLottieView.play(readableMap2, callback2);
                return;
            case 6:
                lynxBytedLottieView.seek(readableMap2, callback2);
                return;
            case 7:
                lynxBytedLottieView.stop(readableMap2, callback2);
                return;
            case '\b':
                lynxBytedLottieView.subscribeUpdateEvent(readableMap2, callback2);
                return;
            case '\t':
                lynxBytedLottieView.getDuration(readableMap2, callback2);
                return;
            case '\n':
                lynxBytedLottieView.pause(readableMap2, callback2);
                return;
            case 11:
                lynxBytedLottieView.takeScreenshot(readableMap2, callback2);
                return;
            case '\f':
                lynxBytedLottieView.requestUIInfo(readableMap2, callback2);
                return;
            case '\r':
                lynxBytedLottieView.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
