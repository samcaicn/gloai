package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: BroadcastPrivacyConfigWrapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastPrivacyConfigWrapper;", "", "()V", "deviceImei", "", "getDeviceImei", "()Ljava/lang/String;", "isCanUseAndroidId", "", "()Z", "setCanUseAndroidId", "(Z)V", "isCanUseIccId", "isCanUseImei", "isCanUseMac", "isCanUseOaId", "setCanUseOaId", "isCanUseOperatorInfo", "isCanUseWifiState", "macAddress", "getMacAddress", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastPrivacyConfigWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.BroadcastPrivacyConfig";
    private boolean isCanUseAndroidId;
    private final boolean isCanUseMac = true;
    private final boolean isCanUseImei = true;
    private final boolean isCanUseIccId = true;
    private final boolean isCanUseWifiState = true;
    private final boolean isCanUseOperatorInfo = true;
    private boolean isCanUseOaId = true;
    private final String macAddress = "";
    private final String deviceImei = "";

    /* renamed from: isCanUseMac, reason: from getter */
    public final boolean getIsCanUseMac() {
        return this.isCanUseMac;
    }

    /* renamed from: isCanUseImei, reason: from getter */
    public final boolean getIsCanUseImei() {
        return this.isCanUseImei;
    }

    /* renamed from: isCanUseIccId, reason: from getter */
    public final boolean getIsCanUseIccId() {
        return this.isCanUseIccId;
    }

    /* renamed from: isCanUseWifiState, reason: from getter */
    public final boolean getIsCanUseWifiState() {
        return this.isCanUseWifiState;
    }

    /* renamed from: isCanUseOperatorInfo, reason: from getter */
    public final boolean getIsCanUseOperatorInfo() {
        return this.isCanUseOperatorInfo;
    }

    /* renamed from: isCanUseOaId, reason: from getter */
    public final boolean getIsCanUseOaId() {
        return this.isCanUseOaId;
    }

    public final void setCanUseOaId(boolean z) {
        this.isCanUseOaId = z;
    }

    /* renamed from: isCanUseAndroidId, reason: from getter */
    public final boolean getIsCanUseAndroidId() {
        return this.isCanUseAndroidId;
    }

    public final void setCanUseAndroidId(boolean z) {
        this.isCanUseAndroidId = z;
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public final String getDeviceImei() {
        return this.deviceImei;
    }
}
