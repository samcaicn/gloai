package com.bytedance.ies.xelement.audiott;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxAudioTTView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<LynxAudioTTView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(LynxAudioTTView lynxAudioTTView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((LynxAudioTTView) ZeusTransformUtils.preCheckCast(lynxAudioTTView, LynxAudioTTView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(LynxAudioTTView lynxAudioTTView, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -934426579:
                if (str.equals("resume")) {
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
            case 3363353:
                if (str.equals("mute")) {
                    c = 2;
                    break;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    c = 3;
                    break;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    c = 4;
                    break;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    c = 5;
                    break;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    c = 6;
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    c = 7;
                    break;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = '\b';
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = '\t';
                    break;
                }
                break;
            case 2095520559:
                if (str.equals("playerInfo")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxAudioTTView.resume(callback2);
                return;
            case 1:
                lynxAudioTTView.boundingClientRect(readableMap2, callback2);
                return;
            case 2:
                lynxAudioTTView.mute(readableMap2, callback2);
                return;
            case 3:
                lynxAudioTTView.play(callback2);
                return;
            case 4:
                lynxAudioTTView.seek(readableMap2, callback2);
                return;
            case 5:
                lynxAudioTTView.stop(callback2);
                return;
            case 6:
                lynxAudioTTView.pause(callback2);
                return;
            case 7:
                lynxAudioTTView.takeScreenshot(readableMap2, callback2);
                return;
            case '\b':
                lynxAudioTTView.requestUIInfo(readableMap2, callback2);
                return;
            case '\t':
                lynxAudioTTView.scrollIntoView(readableMap2);
                return;
            case '\n':
                lynxAudioTTView.playerInfo(callback2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
