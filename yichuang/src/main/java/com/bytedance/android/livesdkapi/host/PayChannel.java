package com.bytedance.android.livesdkapi.host;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum PayChannel {
    WEIXIN("WEIXIN"),
    ALIPAY("ALIPAY"),
    TEST("TEST"),
    FIRE("FIRE"),
    GOOGLE("GooglePay"),
    DIAMOND("DIAMOND"),
    ONECARD("OneCard"),
    VISA("Visa"),
    MASTERCARD("MasterCard"),
    BOKU("Pay by mobile"),
    HUOLI("Huoli"),
    CJ("CJ"),
    UNKNOWN("UNKNOWN");

    String value;

    public static PayChannel valueOf(String str) {
        return (PayChannel) ZeusTransformUtils.preCheckCast(Enum.valueOf(PayChannel.class, str), PayChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getValue() {
        return this.value;
    }

    PayChannel(String str) {
        this.value = str;
    }
}
