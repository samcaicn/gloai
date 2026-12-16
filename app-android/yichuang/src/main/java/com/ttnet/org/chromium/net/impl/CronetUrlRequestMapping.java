package com.ttnet.org.chromium.net.impl;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CronetUrlRequestMapping {
    public static final String TAG = "CronetUrlRequestMapping";
    private static Map<String, CronetUrlRequest> sRequestMapping = new ConcurrentHashMap();

    public static void AddRequest(String str, CronetUrlRequest cronetUrlRequest) {
        if (TextUtils.isEmpty(str) || cronetUrlRequest == null) {
            return;
        }
        sRequestMapping.put(str, cronetUrlRequest);
    }

    public static CronetUrlRequest GetRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (CronetUrlRequest) ZeusTransformUtils.preCheckCast(sRequestMapping.get(str), CronetUrlRequest.class, "com.byted.broadcast.lite");
    }

    public static void RemoveRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sRequestMapping.remove(str);
    }
}
