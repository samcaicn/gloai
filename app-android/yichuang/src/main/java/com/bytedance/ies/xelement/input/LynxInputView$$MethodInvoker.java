package com.bytedance.ies.xelement.input;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxInputView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<LynxInputView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(LynxInputView lynxInputView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((LynxInputView) ZeusTransformUtils.preCheckCast(lynxInputView, LynxInputView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(LynxInputView lynxInputView, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1904435132:
                if (str.equals("controlKeyBoard")) {
                    c = 0;
                    break;
                }
                break;
            case -1725570346:
                if (str.equals("getSelection")) {
                    c = 1;
                    break;
                }
                break;
            case -1148585618:
                if (str.equals("addText")) {
                    c = 2;
                    break;
                }
                break;
            case -906021636:
                if (str.equals("select")) {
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
            case 3027047:
                if (str.equals("blur")) {
                    c = 5;
                    break;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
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
            case 923542547:
                if (str.equals("setSelectionRange")) {
                    c = '\b';
                    break;
                }
                break;
            case 1194478112:
                if (str.equals("setInputFilter")) {
                    c = '\t';
                    break;
                }
                break;
            case 1212545271:
                if (str.equals("sendDelEvent")) {
                    c = '\n';
                    break;
                }
                break;
            case 1406685743:
                if (str.equals("setValue")) {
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
                lynxInputView.controlKeyBoard(readableMap2, callback2);
                return;
            case 1:
                lynxInputView.getSelection(callback2);
                return;
            case 2:
                lynxInputView.addText(readableMap2, callback2);
                return;
            case 3:
                lynxInputView.select(callback2);
                return;
            case 4:
                lynxInputView.boundingClientRect(readableMap2, callback2);
                return;
            case 5:
                lynxInputView.blur(callback2);
                return;
            case 6:
                lynxInputView.focus(callback2);
                return;
            case 7:
                lynxInputView.takeScreenshot(readableMap2, callback2);
                return;
            case '\b':
                lynxInputView.setSelectionRange(readableMap2, callback2);
                return;
            case '\t':
                lynxInputView.setInputFilter(readableMap2);
                return;
            case '\n':
                lynxInputView.sendDelEvent(readableMap2, callback2);
                return;
            case 11:
                lynxInputView.setValue(readableMap2, callback2);
                return;
            case '\f':
                lynxInputView.requestUIInfo(readableMap2, callback2);
                return;
            case '\r':
                lynxInputView.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
