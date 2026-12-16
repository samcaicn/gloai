package com.bytedance.android.livesdkapi.setting;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: HostSettingKey.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdkapi/setting/HostSettingKey;", "", Api.KEY_ENCRYPT_RESP_KEY, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "LIVE_SAAS_CASH_EXCHANGE_ENABLE", "LIVE_SAAS_CASH_EXCHANGE_NEW_STYLE", "LIVE_SAAS_CASH_EXCHANGE_ENTER_TEXT", "LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TITLE", "LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TEXT", "LIVE_SAAS_CASH_EXCHANGE_TIPS", "LIVE_EXCHANGE_AUTHORIZE_ENABLE", "LIVE_EXCHANGE_AUTHORIZATION_ALERT_TEXT", "LIVE_SAAS_EXCHANGE_HOST_NAME", "LIVE_HARDWARE_DECODE_H264_ENABLE", "LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum HostSettingKey {
    LIVE_SAAS_CASH_EXCHANGE_ENABLE("live_saas_cash_exchange_enable"),
    LIVE_SAAS_CASH_EXCHANGE_NEW_STYLE("live_saas_cash_exchange_new_style"),
    LIVE_SAAS_CASH_EXCHANGE_ENTER_TEXT("live_saas_cash_exchange_enter_text"),
    LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TITLE("live_saas_cash_exchange_pay_dialog_title"),
    LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TEXT("live_saas_cash_exchange_pay_dialog_text"),
    LIVE_SAAS_CASH_EXCHANGE_TIPS("live_saas_cash_exchange_tips"),
    LIVE_EXCHANGE_AUTHORIZE_ENABLE("live_saas_cash_exchange_enable_authorize"),
    LIVE_EXCHANGE_AUTHORIZATION_ALERT_TEXT("live_saas_cash_exchange_authorize_alert_text"),
    LIVE_SAAS_EXCHANGE_HOST_NAME("live_saas_exchange_host_name"),
    LIVE_HARDWARE_DECODE_H264_ENABLE("live_hardware_decode_h264_enable"),
    LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE("live_hardward_decode_bytevc1_enable");

    private final String key;

    public static HostSettingKey valueOf(String str) {
        return (HostSettingKey) ZeusTransformUtils.preCheckCast(Enum.valueOf(HostSettingKey.class, str), HostSettingKey.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    HostSettingKey(String str) {
        this.key = str;
    }

    public final String getKey() {
        return this.key;
    }
}
