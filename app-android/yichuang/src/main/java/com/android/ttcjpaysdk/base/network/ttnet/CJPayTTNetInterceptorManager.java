package com.android.ttcjpaysdk.base.network.ttnet;

import com.bytedance.retrofit2.intercept.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTTNetInterceptorManager {
    private static List<Interceptor> mTTNetInterceptor = new ArrayList();

    public static void addTTNetInterceptor(String str, Interceptor interceptor) {
        mTTNetInterceptor.add((Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, "com.byted.broadcast.lite"));
    }

    public static List<Interceptor> getTTNetInterceptors() {
        return mTTNetInterceptor;
    }
}
