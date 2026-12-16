package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class NetworkAgentConfig implements Parcelable {
    public static final Parcelable.Creator<NetworkAgentConfig> CREATOR = new Parcelable.Creator<NetworkAgentConfig>() { // from class: android.net.NetworkAgentConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkAgentConfig createFromParcel(Parcel in) {
            NetworkAgentConfig networkAgentConfig = new NetworkAgentConfig();
            networkAgentConfig.allowBypass = in.readInt() != 0;
            networkAgentConfig.explicitlySelected = in.readInt() != 0;
            networkAgentConfig.acceptUnvalidated = in.readInt() != 0;
            networkAgentConfig.acceptPartialConnectivity = in.readInt() != 0;
            networkAgentConfig.subscriberId = in.readString();
            networkAgentConfig.provisioningNotificationDisabled = in.readInt() != 0;
            networkAgentConfig.skip464xlat = in.readInt() != 0;
            networkAgentConfig.legacyType = in.readInt();
            networkAgentConfig.legacyTypeName = in.readString();
            networkAgentConfig.legacySubType = in.readInt();
            networkAgentConfig.legacySubTypeName = in.readString();
            networkAgentConfig.mLegacyExtraInfo = in.readString();
            networkAgentConfig.excludeLocalRouteVpn = in.readInt() != 0;
            networkAgentConfig.mVpnRequiresValidation = in.readInt() != 0;
            return networkAgentConfig;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkAgentConfig[] newArray(int size) {
            return new NetworkAgentConfig[size];
        }
    };
    public boolean acceptPartialConnectivity;
    public boolean acceptUnvalidated;
    public boolean allowBypass;
    public boolean excludeLocalRouteVpn;
    public boolean explicitlySelected;
    public transient boolean hasShownBroken;
    public int legacySubType;
    public String legacySubTypeName;
    public int legacyType;
    public String legacyTypeName;
    private String mLegacyExtraInfo;
    private boolean mVpnRequiresValidation;
    public boolean provisioningNotificationDisabled;
    public boolean skip464xlat;
    public String subscriberId;

    public boolean isExplicitlySelected() {
        return this.explicitlySelected;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public boolean isBypassableVpn() {
        return this.allowBypass;
    }

    public boolean isUnvalidatedConnectivityAcceptable() {
        return this.acceptUnvalidated;
    }

    public boolean isPartialConnectivityAcceptable() {
        return this.acceptPartialConnectivity;
    }

    public boolean isProvisioningNotificationEnabled() {
        return !this.provisioningNotificationDisabled;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public String getSubscriberId() {
        return this.subscriberId;
    }

    public boolean isNat64DetectionEnabled() {
        return !this.skip464xlat;
    }

    public int getLegacyType() {
        return this.legacyType;
    }

    public String getLegacyTypeName() {
        return this.legacyTypeName;
    }

    public String getLegacyExtraInfo() {
        return this.mLegacyExtraInfo;
    }

    public boolean areLocalRoutesExcludedForVpn() {
        return this.excludeLocalRouteVpn;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public boolean isVpnValidationRequired() {
        return this.mVpnRequiresValidation;
    }

    public NetworkAgentConfig() {
        this.legacyType = -1;
        this.legacySubType = -1;
        this.legacyTypeName = ProxyInfo.LOCAL_EXCL_LIST;
        this.legacySubTypeName = ProxyInfo.LOCAL_EXCL_LIST;
        this.mLegacyExtraInfo = ProxyInfo.LOCAL_EXCL_LIST;
        this.excludeLocalRouteVpn = false;
        this.mVpnRequiresValidation = false;
    }

    public NetworkAgentConfig(NetworkAgentConfig nac) {
        this.legacyType = -1;
        this.legacySubType = -1;
        this.legacyTypeName = ProxyInfo.LOCAL_EXCL_LIST;
        this.legacySubTypeName = ProxyInfo.LOCAL_EXCL_LIST;
        this.mLegacyExtraInfo = ProxyInfo.LOCAL_EXCL_LIST;
        this.excludeLocalRouteVpn = false;
        this.mVpnRequiresValidation = false;
        if (nac != null) {
            this.allowBypass = nac.allowBypass;
            this.explicitlySelected = nac.explicitlySelected;
            this.acceptUnvalidated = nac.acceptUnvalidated;
            this.acceptPartialConnectivity = nac.acceptPartialConnectivity;
            this.subscriberId = nac.subscriberId;
            this.provisioningNotificationDisabled = nac.provisioningNotificationDisabled;
            this.skip464xlat = nac.skip464xlat;
            this.legacyType = nac.legacyType;
            this.legacyTypeName = nac.legacyTypeName;
            this.legacySubType = nac.legacySubType;
            this.legacySubTypeName = nac.legacySubTypeName;
            this.mLegacyExtraInfo = nac.mLegacyExtraInfo;
            this.excludeLocalRouteVpn = nac.excludeLocalRouteVpn;
            this.mVpnRequiresValidation = nac.mVpnRequiresValidation;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private final NetworkAgentConfig mConfig = new NetworkAgentConfig();

        public Builder setExplicitlySelected(boolean explicitlySelected) {
            this.mConfig.explicitlySelected = explicitlySelected;
            return this;
        }

        public Builder setUnvalidatedConnectivityAcceptable(boolean unvalidatedConnectivityAcceptable) {
            this.mConfig.acceptUnvalidated = unvalidatedConnectivityAcceptable;
            return this;
        }

        public Builder setPartialConnectivityAcceptable(boolean partialConnectivityAcceptable) {
            this.mConfig.acceptPartialConnectivity = partialConnectivityAcceptable;
            return this;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder setSubscriberId(String subscriberId) {
            this.mConfig.subscriberId = subscriberId;
            return this;
        }

        public Builder setNat64DetectionEnabled(boolean enabled) {
            this.mConfig.skip464xlat = !enabled;
            return this;
        }

        public Builder setProvisioningNotificationEnabled(boolean enabled) {
            this.mConfig.provisioningNotificationDisabled = !enabled;
            return this;
        }

        public Builder setLegacyType(int legacyType) {
            this.mConfig.legacyType = legacyType;
            return this;
        }

        public Builder setLegacySubType(int legacySubType) {
            this.mConfig.legacySubType = legacySubType;
            return this;
        }

        public Builder setLegacyTypeName(String legacyTypeName) {
            this.mConfig.legacyTypeName = legacyTypeName;
            return this;
        }

        public Builder setLegacySubTypeName(String legacySubTypeName) {
            this.mConfig.legacySubTypeName = legacySubTypeName;
            return this;
        }

        public Builder setLegacyExtraInfo(String legacyExtraInfo) {
            this.mConfig.mLegacyExtraInfo = legacyExtraInfo;
            return this;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder setVpnRequiresValidation(boolean vpnRequiresValidation) {
            this.mConfig.mVpnRequiresValidation = vpnRequiresValidation;
            return this;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder setBypassableVpn(boolean allowBypass) {
            this.mConfig.allowBypass = allowBypass;
            return this;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder setLocalRoutesExcludedForVpn(boolean excludeLocalRoutes) {
            if (!SdkLevel.isAtLeastT()) {
                throw new UnsupportedOperationException("Method is not supported");
            }
            this.mConfig.excludeLocalRouteVpn = excludeLocalRoutes;
            return this;
        }

        public NetworkAgentConfig build() {
            return this.mConfig;
        }
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NetworkAgentConfig that = (NetworkAgentConfig) o;
        if (this.allowBypass == that.allowBypass && this.explicitlySelected == that.explicitlySelected && this.acceptUnvalidated == that.acceptUnvalidated && this.acceptPartialConnectivity == that.acceptPartialConnectivity && this.provisioningNotificationDisabled == that.provisioningNotificationDisabled && this.skip464xlat == that.skip464xlat && this.legacyType == that.legacyType && this.legacySubType == that.legacySubType && Objects.equals(this.subscriberId, that.subscriberId) && Objects.equals(this.legacyTypeName, that.legacyTypeName) && Objects.equals(this.legacySubTypeName, that.legacySubTypeName) && Objects.equals(this.mLegacyExtraInfo, that.mLegacyExtraInfo) && this.excludeLocalRouteVpn == that.excludeLocalRouteVpn && this.mVpnRequiresValidation == that.mVpnRequiresValidation) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.allowBypass), Boolean.valueOf(this.explicitlySelected), Boolean.valueOf(this.acceptUnvalidated), Boolean.valueOf(this.acceptPartialConnectivity), Boolean.valueOf(this.provisioningNotificationDisabled), this.subscriberId, Boolean.valueOf(this.skip464xlat), Integer.valueOf(this.legacyType), Integer.valueOf(this.legacySubType), this.legacyTypeName, this.legacySubTypeName, this.mLegacyExtraInfo, Boolean.valueOf(this.excludeLocalRouteVpn), Boolean.valueOf(this.mVpnRequiresValidation));
    }

    public String toString() {
        return "NetworkAgentConfig { allowBypass = " + this.allowBypass + ", explicitlySelected = " + this.explicitlySelected + ", acceptUnvalidated = " + this.acceptUnvalidated + ", acceptPartialConnectivity = " + this.acceptPartialConnectivity + ", provisioningNotificationDisabled = " + this.provisioningNotificationDisabled + ", subscriberId = '" + this.subscriberId + "', skip464xlat = " + this.skip464xlat + ", legacyType = " + this.legacyType + ", legacySubType = " + this.legacySubType + ", hasShownBroken = " + this.hasShownBroken + ", legacyTypeName = '" + this.legacyTypeName + "', legacySubTypeName = '" + this.legacySubTypeName + "', legacyExtraInfo = '" + this.mLegacyExtraInfo + "', excludeLocalRouteVpn = '" + this.excludeLocalRouteVpn + "', vpnRequiresValidation = '" + this.mVpnRequiresValidation + "'}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.allowBypass ? 1 : 0);
        parcel.writeInt(this.explicitlySelected ? 1 : 0);
        parcel.writeInt(this.acceptUnvalidated ? 1 : 0);
        parcel.writeInt(this.acceptPartialConnectivity ? 1 : 0);
        parcel.writeString(this.subscriberId);
        parcel.writeInt(this.provisioningNotificationDisabled ? 1 : 0);
        parcel.writeInt(this.skip464xlat ? 1 : 0);
        parcel.writeInt(this.legacyType);
        parcel.writeString(this.legacyTypeName);
        parcel.writeInt(this.legacySubType);
        parcel.writeString(this.legacySubTypeName);
        parcel.writeString(this.mLegacyExtraInfo);
        parcel.writeInt(this.excludeLocalRouteVpn ? 1 : 0);
        parcel.writeInt(this.mVpnRequiresValidation ? 1 : 0);
    }
}
