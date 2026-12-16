package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class EthernetNetworkUpdateRequest implements Parcelable {
    public static final Parcelable.Creator<EthernetNetworkUpdateRequest> CREATOR = new Parcelable.Creator<EthernetNetworkUpdateRequest>() { // from class: android.net.EthernetNetworkUpdateRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EthernetNetworkUpdateRequest[] newArray(int size) {
            return new EthernetNetworkUpdateRequest[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EthernetNetworkUpdateRequest createFromParcel(Parcel source) {
            return new EthernetNetworkUpdateRequest(source);
        }
    };
    private final IpConfiguration mIpConfig;
    private final NetworkCapabilities mNetworkCapabilities;

    public IpConfiguration getIpConfiguration() {
        if (this.mIpConfig == null) {
            return null;
        }
        return new IpConfiguration(this.mIpConfig);
    }

    public NetworkCapabilities getNetworkCapabilities() {
        if (this.mNetworkCapabilities == null) {
            return null;
        }
        return new NetworkCapabilities(this.mNetworkCapabilities);
    }

    private EthernetNetworkUpdateRequest(IpConfiguration ipConfig, NetworkCapabilities networkCapabilities) {
        this.mIpConfig = ipConfig;
        this.mNetworkCapabilities = networkCapabilities;
    }

    private EthernetNetworkUpdateRequest(Parcel source) {
        Objects.requireNonNull(source);
        this.mIpConfig = (IpConfiguration) source.readParcelable(IpConfiguration.class.getClassLoader(), IpConfiguration.class);
        this.mNetworkCapabilities = (NetworkCapabilities) source.readParcelable(NetworkCapabilities.class.getClassLoader(), NetworkCapabilities.class);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private IpConfiguration mBuilderIpConfig;
        private NetworkCapabilities mBuilderNetworkCapabilities;

        public Builder() {
        }

        public Builder(EthernetNetworkUpdateRequest request) {
            Objects.requireNonNull(request);
            this.mBuilderIpConfig = request.mIpConfig == null ? null : new IpConfiguration(request.mIpConfig);
            this.mBuilderNetworkCapabilities = request.mNetworkCapabilities != null ? new NetworkCapabilities(request.mNetworkCapabilities) : null;
        }

        public Builder setIpConfiguration(IpConfiguration ipConfig) {
            this.mBuilderIpConfig = ipConfig == null ? null : new IpConfiguration(ipConfig);
            return this;
        }

        public Builder setNetworkCapabilities(NetworkCapabilities nc) {
            this.mBuilderNetworkCapabilities = nc == null ? null : new NetworkCapabilities(nc);
            return this;
        }

        public EthernetNetworkUpdateRequest build() {
            if (this.mBuilderIpConfig == null && this.mBuilderNetworkCapabilities == null) {
                throw new IllegalStateException("Cannot construct an empty EthernetNetworkUpdateRequest");
            }
            return new EthernetNetworkUpdateRequest(this.mBuilderIpConfig, this.mBuilderNetworkCapabilities);
        }
    }

    public String toString() {
        return "EthernetNetworkUpdateRequest{mIpConfig=" + this.mIpConfig + ", mNetworkCapabilities=" + this.mNetworkCapabilities + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EthernetNetworkUpdateRequest that = (EthernetNetworkUpdateRequest) o;
        if (Objects.equals(that.getIpConfiguration(), this.mIpConfig) && Objects.equals(that.getNetworkCapabilities(), this.mNetworkCapabilities)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mIpConfig, this.mNetworkCapabilities);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mIpConfig, flags);
        dest.writeParcelable(this.mNetworkCapabilities, flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
