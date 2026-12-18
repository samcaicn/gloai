package com.android.ttcjpaysdk.base.network.okhttp;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.u_;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayHSInterceptorManager {
    private static Map<String, u> mOKHttpInterceptor;

    public static void addOKHttpInterceptor(String str, u uVar) {
        mOKHttpInterceptor.put(str, (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, "com.byted.broadcast.lite"));
    }

    public static List<u> getOKHttpInterceptors() {
        Map<String, u> map = mOKHttpInterceptor;
        if (map == null) {
            return null;
        }
        return (List) ZeusTransformUtils.preCheckCast(map.values(), List.class, "com.byted.broadcast.lite");
    }
}
