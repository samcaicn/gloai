package com.apmplus.sdk.cloudmessage;

import android.text.TextUtils;
import com.monitor.cloudmessage.config.SDKCloudInitConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SDKCloudManager {

    /* renamed from: a, reason: collision with root package name */
    private static final SDKCloudManager f898a = new SDKCloudManager();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, SDKCloud> f899b = new ConcurrentHashMap<>();

    public static SDKCloudManager getInstance() {
        return f898a;
    }

    private SDKCloudManager() {
    }

    public void init(SDKCloudInitConfig sDKCloudInitConfig) {
        if (!(sDKCloudInitConfig == null && TextUtils.isEmpty(sDKCloudInitConfig.getAid())) && ((SDKCloud) ZeusTransformUtils.preCheckCast(f899b.get(sDKCloudInitConfig.getAid()), SDKCloud.class, "com.byted.broadcast.lite")) == null) {
            f899b.put(sDKCloudInitConfig.getAid(), new SDKCloud(sDKCloudInitConfig));
        }
    }

    public static SDKCloud getSDKCloud(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (SDKCloud) ZeusTransformUtils.preCheckCast(f899b.get(str), SDKCloud.class, "com.byted.broadcast.lite");
    }
}
