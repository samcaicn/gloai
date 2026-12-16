package android.net.nsd;

import android.net.Network;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class DiscoveryRequest implements Parcelable {
    public static final Parcelable.Creator<DiscoveryRequest> CREATOR = new Parcelable.Creator<DiscoveryRequest>() { // from class: android.net.nsd.DiscoveryRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscoveryRequest createFromParcel(Parcel in) {
            int protocolType = in.readInt();
            String serviceType = in.readString();
            String subtype = in.readString();
            Network network = (Network) in.readParcelable(Network.class.getClassLoader(), Network.class);
            return new DiscoveryRequest(protocolType, serviceType, subtype, network);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscoveryRequest[] newArray(int size) {
            return new DiscoveryRequest[size];
        }
    };
    private final Network mNetwork;
    private final int mProtocolType;
    private final String mServiceType;
    private final String mSubtype;

    private DiscoveryRequest(int protocolType, String serviceType, String subtype, Network network) {
        this.mProtocolType = protocolType;
        this.mServiceType = serviceType;
        this.mSubtype = subtype;
        this.mNetwork = network;
    }

    public String getServiceType() {
        return this.mServiceType;
    }

    public String getSubtype() {
        return this.mSubtype;
    }

    public int getProtocolType() {
        return this.mProtocolType;
    }

    public Network getNetwork() {
        return this.mNetwork;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", protocolType: ").append(this.mProtocolType).append(", serviceType: ").append(this.mServiceType).append(", subtype: ").append(this.mSubtype).append(", network: ").append(this.mNetwork);
        return sb.toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryRequest)) {
            return false;
        }
        DiscoveryRequest otherRequest = (DiscoveryRequest) other;
        return this.mProtocolType == otherRequest.mProtocolType && Objects.equals(this.mServiceType, otherRequest.mServiceType) && Objects.equals(this.mSubtype, otherRequest.mSubtype) && Objects.equals(this.mNetwork, otherRequest.mNetwork);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mProtocolType), this.mServiceType, this.mSubtype, this.mNetwork);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mProtocolType);
        dest.writeString(this.mServiceType);
        dest.writeString(this.mSubtype);
        dest.writeParcelable(this.mNetwork, flags);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private Network mNetwork;
        private final int mProtocolType;
        private String mServiceType;
        private String mSubtype;

        public Builder(String serviceType) {
            this(1, serviceType);
        }

        public Builder(int protocolType, String serviceType) {
            NsdManager.checkProtocol(protocolType);
            this.mProtocolType = protocolType;
            setServiceType(serviceType);
        }

        public Builder setServiceType(String serviceType) {
            if (TextUtils.isEmpty(serviceType)) {
                throw new IllegalArgumentException("Service type cannot be empty");
            }
            this.mServiceType = serviceType;
            return this;
        }

        public Builder setSubtype(String subtype) {
            this.mSubtype = subtype;
            return this;
        }

        public Builder setNetwork(Network network) {
            this.mNetwork = network;
            return this;
        }

        public DiscoveryRequest build() {
            return new DiscoveryRequest(this.mProtocolType, this.mServiceType, this.mSubtype, this.mNetwork);
        }
    }
}
