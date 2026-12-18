package com.lynx.tasm.ui.image.a_;

import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxNetworkImageRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d extends com.facebook.imagepipeline.k.b {
    private final ReadableMap a;

    public static d a(com.facebook.imagepipeline.k.c cVar, ReadableMap readableMap) {
        return new d(cVar, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.facebook.imagepipeline.k.c cVar, ReadableMap readableMap) {
        super(cVar);
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        this.a = readableMap2;
    }
}
