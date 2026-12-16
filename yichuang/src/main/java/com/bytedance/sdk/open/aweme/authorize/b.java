package com.bytedance.sdk.open.aweme.authorize;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {

    @SerializedName("web_trusted_host_list")
    public List<String> a = null;

    public static b a() {
        b bVar = (b) ZeusTransformUtils.preCheckCast(com.bytedance.sdk.open.aweme.c.c.b.a().a("open_sdk_auth_config", b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return bVar == null ? new b() : bVar;
    }
}
