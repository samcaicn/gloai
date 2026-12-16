package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LivePlayerHostFlavor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/LivePlayerHostFlavor;", "", "(Ljava/lang/String;I)V", "DOU_YIN", "DOU_YIN_LITE", "HOT_SOON", "SAAS", "DEFAULT", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum LivePlayerHostFlavor {
    DOU_YIN,
    DOU_YIN_LITE,
    HOT_SOON,
    SAAS,
    DEFAULT;

    public static LivePlayerHostFlavor valueOf(String str) {
        return (LivePlayerHostFlavor) ZeusTransformUtils.preCheckCast(Enum.valueOf(LivePlayerHostFlavor.class, str), LivePlayerHostFlavor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
