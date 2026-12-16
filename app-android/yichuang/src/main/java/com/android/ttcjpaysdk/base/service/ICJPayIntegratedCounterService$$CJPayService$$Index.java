package com.android.ttcjpaysdk.base.service;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ICJPayIntegratedCounterService$$CJPayService$$Index {
    public static void initService(Map<Class, ICJPayService> map) {
        ((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).put(ICJPayIntegratedCounterService.class, createService("com.android.ttcjpaysdk.integrated.counter.CJPayCounterProvider"));
    }

    private static ICJPayService createService(String str) {
        try {
            return (ICJPayService) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName(str, "com.byted.broadcast.lite").newInstance(), ICJPayService.class, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            return null;
        }
    }
}
