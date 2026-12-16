package com.bytedance.android.livesdkapi.commerce;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveECCommerce {
    public static IHostCommerceServiceLive getCommerceInstanceWithReflect() {
        try {
            return (IHostCommerceServiceLive) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.android.livesdk.livecommerce.ECLiveCommerce", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredMethod("getCommerceService", new Class[0]).invoke(null, new Object[0]), IHostCommerceServiceLive.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
