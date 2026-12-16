package com.bytedance.android.openbroadcast.plugin;

import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.base.api.LocationProviderWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BroadcastHostPermission.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/BroadcastHostPermission;", "Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "configWrapper", "Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastPrivacyConfigWrapper;", "(Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastPrivacyConfigWrapper;)V", "alist", "", "getAndroidID", "", "getDevImei", "getDevOaid", "getMacAddress", "getTTLocation", "Lcom/bytedance/android/live/base/api/LocationProviderWrapper;", "isCanGetAndUseAndroidID", "isCanUseLocation", "isCanUsePhoneState", "isCanUseWifiState", "isCanUseWriteExternal", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastHostPermission implements IHostPermissionWrapper {
    private final BroadcastPrivacyConfigWrapper configWrapper;

    public boolean alist() {
        return true;
    }

    public String getAndroidID() {
        return null;
    }

    public String getDevImei() {
        return null;
    }

    public String getDevOaid() {
        return null;
    }

    public LocationProviderWrapper getTTLocation() {
        return null;
    }

    public boolean isCanUseLocation() {
        return true;
    }

    public boolean isCanUseWriteExternal() {
        return false;
    }

    public BroadcastHostPermission(BroadcastPrivacyConfigWrapper broadcastPrivacyConfigWrapper) {
        l.e(broadcastPrivacyConfigWrapper, "configWrapper");
        this.configWrapper = broadcastPrivacyConfigWrapper;
    }

    public boolean isCanUsePhoneState() {
        return this.configWrapper.getIsCanUseImei();
    }

    public boolean isCanUseWifiState() {
        return this.configWrapper.getIsCanUseMac();
    }

    public String getMacAddress() {
        return this.configWrapper.getMacAddress();
    }

    public boolean isCanGetAndUseAndroidID() {
        return this.configWrapper.getIsCanUseAndroidId();
    }
}
