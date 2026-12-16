package android.net;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkState implements Parcelable {
    private static final boolean VALIDATE_ROAMING_STATE = false;
    public final int legacyNetworkType;
    public final LinkProperties linkProperties;
    public final Network network;
    public final NetworkCapabilities networkCapabilities;
    public final NetworkInfo networkInfo;
    public final String subscriberId;
    public static final NetworkState EMPTY = new NetworkState();
    public static final Parcelable.Creator<NetworkState> CREATOR = new Parcelable.Creator<NetworkState>() { // from class: android.net.NetworkState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkState createFromParcel(Parcel in) {
            return new NetworkState(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkState[] newArray(int size) {
            return new NetworkState[size];
        }
    };

    private NetworkState() {
        this.networkInfo = null;
        this.linkProperties = null;
        this.networkCapabilities = null;
        this.network = null;
        this.subscriberId = null;
        this.legacyNetworkType = 0;
    }

    public NetworkState(int legacyNetworkType, LinkProperties linkProperties, NetworkCapabilities networkCapabilities, Network network, String subscriberId) {
        this(legacyNetworkType, new NetworkInfo(legacyNetworkType, 0, null, null), linkProperties, networkCapabilities, network, subscriberId);
    }

    public NetworkState(NetworkInfo networkInfo, LinkProperties linkProperties, NetworkCapabilities networkCapabilities, Network network, String subscriberId) {
        this(networkInfo.getType(), networkInfo, linkProperties, networkCapabilities, network, subscriberId);
    }

    public NetworkState(int legacyNetworkType, NetworkInfo networkInfo, LinkProperties linkProperties, NetworkCapabilities networkCapabilities, Network network, String subscriberId) {
        this.networkInfo = networkInfo;
        this.linkProperties = linkProperties;
        this.networkCapabilities = networkCapabilities;
        this.network = network;
        this.subscriberId = subscriberId;
        this.legacyNetworkType = legacyNetworkType;
    }

    public NetworkState(Parcel in) {
        this.networkInfo = (NetworkInfo) in.readParcelable(null);
        this.linkProperties = (LinkProperties) in.readParcelable(null);
        this.networkCapabilities = (NetworkCapabilities) in.readParcelable(null);
        this.network = (Network) in.readParcelable(null);
        this.subscriberId = in.readString();
        this.legacyNetworkType = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeParcelable(this.networkInfo, flags);
        out.writeParcelable(this.linkProperties, flags);
        out.writeParcelable(this.networkCapabilities, flags);
        out.writeParcelable(this.network, flags);
        out.writeString(this.subscriberId);
        out.writeInt(this.legacyNetworkType);
    }
}
