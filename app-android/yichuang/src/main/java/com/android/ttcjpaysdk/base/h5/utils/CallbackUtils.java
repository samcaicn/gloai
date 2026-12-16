package com.android.ttcjpaysdk.base.h5.utils;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNamePasswordCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CallbackUtils {
    private static TTCJPayRealNamePasswordCallback realNamePasswordCallback;

    public static TTCJPayRealNamePasswordCallback getRealNamePasswordCallback() {
        return realNamePasswordCallback;
    }

    public static void setRealNamePasswordCallback(TTCJPayRealNamePasswordCallback tTCJPayRealNamePasswordCallback) {
        realNamePasswordCallback = (TTCJPayRealNamePasswordCallback) ZeusTransformUtils.wrapperContextForParams(tTCJPayRealNamePasswordCallback, TTCJPayRealNamePasswordCallback.class, "com.byted.broadcast.lite");
    }

    public static void releaseAll() {
        realNamePasswordCallback = null;
    }
}
