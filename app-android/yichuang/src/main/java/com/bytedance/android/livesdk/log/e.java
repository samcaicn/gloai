package com.bytedance.android.livesdk.log;

import android.text.TextUtils;
import java.util.HashMap;

/* compiled from: LiveAssetLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    public static void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("asset_id", str2);
        }
        j.b().c("ttlive_asset", hashMap);
    }
}
