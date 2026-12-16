package com.bytedance.applog;

import com.bytedance.applog.util.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AppLogManager {
    public static IAppLogInstance getInstance(String str) {
        if (Utils.isEmpty(str)) {
            return null;
        }
        return AppLogHelper.getInstanceByAppId(str);
    }
}
