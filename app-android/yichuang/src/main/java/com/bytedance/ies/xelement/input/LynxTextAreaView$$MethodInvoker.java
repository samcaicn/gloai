package com.bytedance.ies.xelement.input;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTextAreaView$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<LynxTextAreaView> {
    @Override // com.lynx.tasm.behavior.utils.a
    public /* synthetic */ void invoke(LynxTextAreaView lynxTextAreaView, String str, ReadableMap readableMap, Callback callback) {
        invoke2((LynxTextAreaView) ZeusTransformUtils.preCheckCast(lynxTextAreaView, LynxTextAreaView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(LynxTextAreaView lynxTextAreaView, String str, ReadableMap readableMap, Callback callback) {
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
            case -1436387831:
                if (str.equals("addMention")) {
                    c = 2;
                    break;
                }
                break;
            case -1148585618:
                if (str.equals("addText")) {
                    c = 3;
                    break;
                }
                break;
            case -906021636:
                if (str.equals("select")) {
                    c = 4;
                    break;
                }
                break;
            case -366821380:
                if (str.equals("resetSelectionMenu")) {
                    c = 5;
                    break;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 6;
                    break;
                }
                break;
            case 3027047:
                if (str.equals("blur")) {
                    c = 7;
                    break;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
                    c = '\b';
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    c = '\t';
                    break;
                }
                break;
            case 923542547:
                if (str.equals("setSelectionRange")) {
                    c = '\n';
                    break;
                }
                break;
            case 1073937649:
                if (str.equals("getTextInfo")) {
                    c = 11;
                    break;
                }
                break;
            case 1194478112:
                if (str.equals("setInputFilter")) {
                    c = '\f';
                    break;
                }
                break;
            case 1212545271:
                if (str.equals("sendDelEvent")) {
                    c = '\r';
                    break;
                }
                break;
            case 1406685743:
                if (str.equals("setValue")) {
                    c = 14;
                    break;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = 15;
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                lynxTextAreaView.controlKeyBoard(readableMap2, callback2);
                return;
            case 1:
                lynxTextAreaView.getSelection(callback2);
                return;
            case 2:
                lynxTextAreaView.addMention(readableMap2, callback2);
                return;
            case 3:
                lynxTextAreaView.addText(readableMap2, callback2);
                return;
            case 4:
                lynxTextAreaView.select(callback2);
                return;
            case 5:
                lynxTextAreaView.resetSelectionMenu();
                return;
            case 6:
                lynxTextAreaView.boundingClientRect(readableMap2, callback2);
                return;
            case 7:
                lynxTextAreaView.blur(callback2);
                return;
            case '\b':
                lynxTextAreaView.focus(callback2);
                return;
            case '\t':
                lynxTextAreaView.takeScreenshot(readableMap2, callback2);
                return;
            case '\n':
                lynxTextAreaView.setSelectionRange(readableMap2, callback2);
                return;
            case 11:
                lynxTextAreaView.getTextInfo(callback2);
                return;
            case '\f':
                lynxTextAreaView.setInputFilter(readableMap2);
                return;
            case '\r':
                lynxTextAreaView.sendDelEvent(readableMap2, callback2);
                return;
            case 14:
                lynxTextAreaView.setValue(readableMap2, callback2);
                return;
            case 15:
                lynxTextAreaView.requestUIInfo(readableMap2, callback2);
                return;
            case 16:
                lynxTextAreaView.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(3);
                return;
        }
    }
}
