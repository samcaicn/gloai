package com.lynx.tasm.ui.image;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UIFilterImage$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<UIFilterImage> {
    public /* synthetic */ void invoke(LynxBaseUI lynxBaseUI, String str, ReadableMap readableMap, Callback callback) {
        invoke((UIFilterImage) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIFilterImage.class, "com.byted.broadcast.lite"), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite"), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"));
    }

    public void invoke(UIFilterImage uIFilterImage, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    c = 0;
                    break;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    c = 1;
                    break;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = 2;
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                uIFilterImage.boundingClientRect(readableMap2, callback2);
                return;
            case 1:
                uIFilterImage.takeScreenshot(readableMap2, callback2);
                return;
            case 2:
                uIFilterImage.requestUIInfo(readableMap2, callback2);
                return;
            case 3:
                uIFilterImage.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(new Object[]{3});
                return;
        }
    }
}
