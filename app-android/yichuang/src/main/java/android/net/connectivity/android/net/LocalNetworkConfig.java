package android.net.connectivity.android.net;

import android.net.NetworkRequest;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class LocalNetworkConfig implements Parcelable {
    public static final Parcelable.Creator<LocalNetworkConfig> CREATOR = new Parcelable.Creator<LocalNetworkConfig>() { // from class: android.net.connectivity.android.net.LocalNetworkConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocalNetworkConfig createFromParcel(Parcel in) {
            NetworkRequest upstreamSelector = (NetworkRequest) in.readParcelable(null);
            MulticastRoutingConfig upstreamConfig = (MulticastRoutingConfig) in.readParcelable(null);
            MulticastRoutingConfig downstreamConfig = (MulticastRoutingConfig) in.readParcelable(null);
            return new LocalNetworkConfig(upstreamSelector, upstreamConfig, downstreamConfig);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocalNetworkConfig[] newArray(int size) {
            return new LocalNetworkConfig[size];
        }
    };
    private final MulticastRoutingConfig mDownstreamMulticastRoutingConfig;
    private final MulticastRoutingConfig mUpstreamMulticastRoutingConfig;
    private final NetworkRequest mUpstreamSelector;

    private LocalNetworkConfig(NetworkRequest upstreamSelector, MulticastRoutingConfig upstreamConfig, MulticastRoutingConfig downstreamConfig) {
        this.mUpstreamSelector = upstreamSelector;
        if (upstreamConfig != null) {
            this.mUpstreamMulticastRoutingConfig = upstreamConfig;
        } else {
            this.mUpstreamMulticastRoutingConfig = MulticastRoutingConfig.CONFIG_FORWARD_NONE;
        }
        if (downstreamConfig != null) {
            this.mDownstreamMulticastRoutingConfig = downstreamConfig;
        } else {
            this.mDownstreamMulticastRoutingConfig = MulticastRoutingConfig.CONFIG_FORWARD_NONE;
        }
    }

    public NetworkRequest getUpstreamSelector() {
        return this.mUpstreamSelector;
    }

    public MulticastRoutingConfig getUpstreamMulticastRoutingConfig() {
        return this.mUpstreamMulticastRoutingConfig;
    }

    public MulticastRoutingConfig getDownstreamMulticastRoutingConfig() {
        return this.mDownstreamMulticastRoutingConfig;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mUpstreamSelector, flags);
        dest.writeParcelable(this.mUpstreamMulticastRoutingConfig, flags);
        dest.writeParcelable(this.mDownstreamMulticastRoutingConfig, flags);
    }

    public String toString() {
        return "LocalNetworkConfig{UpstreamSelector=" + this.mUpstreamSelector + ", UpstreamMulticastConfig=" + this.mUpstreamMulticastRoutingConfig + ", DownstreamMulticastConfig=" + this.mDownstreamMulticastRoutingConfig + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private MulticastRoutingConfig mDownstreamMulticastRoutingConfig;
        private MulticastRoutingConfig mUpstreamMulticastRoutingConfig;
        private NetworkRequest mUpstreamSelector;

        public Builder setUpstreamSelector(NetworkRequest upstreamSelector) {
            this.mUpstreamSelector = upstreamSelector;
            return this;
        }

        public Builder setUpstreamMulticastRoutingConfig(MulticastRoutingConfig cfg) {
            this.mUpstreamMulticastRoutingConfig = cfg;
            return this;
        }

        public Builder setDownstreamMulticastRoutingConfig(MulticastRoutingConfig cfg) {
            this.mDownstreamMulticastRoutingConfig = cfg;
            return this;
        }

        public LocalNetworkConfig build() {
            return new LocalNetworkConfig(this.mUpstreamSelector, this.mUpstreamMulticastRoutingConfig, this.mDownstreamMulticastRoutingConfig);
        }
    }
}
