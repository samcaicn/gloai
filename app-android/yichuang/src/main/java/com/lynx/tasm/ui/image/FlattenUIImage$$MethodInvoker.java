package com.lynx.tasm.ui.image;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FlattenUIImage$$MethodInvoker implements com.lynx.tasm.behavior.utils.a<FlattenUIImage> {
    public /* synthetic */ void invoke(LynxBaseUI lynxBaseUI, String str, ReadableMap readableMap, Callback callback) {
        invoke((FlattenUIImage) ZeusTransformUtils.preCheckCast(lynxBaseUI, FlattenUIImage.class, "com.byted.broadcast.lite"), str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite"), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"));
    }

    public void invoke(FlattenUIImage flattenUIImage, String str, ReadableMap readableMap, Callback callback) {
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
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    c = 1;
                    break;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                flattenUIImage.boundingClientRect(readableMap2, callback2);
                return;
            case 1:
                flattenUIImage.requestUIInfo(readableMap2, callback2);
                return;
            case 2:
                flattenUIImage.scrollIntoView(readableMap2);
                return;
            default:
                callback2.invoke(new Object[]{3});
                return;
        }
    }
}
