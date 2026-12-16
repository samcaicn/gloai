package android.net;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class LocalNetworkInfo implements Parcelable {
    public static final Parcelable.Creator<LocalNetworkInfo> CREATOR = new Parcelable.Creator<LocalNetworkInfo>() { // from class: android.net.LocalNetworkInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocalNetworkInfo createFromParcel(Parcel in) {
            Network upstreamNetwork = (Network) in.readParcelable(null);
            return new LocalNetworkInfo(upstreamNetwork);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocalNetworkInfo[] newArray(int size) {
            return new LocalNetworkInfo[size];
        }
    };
    private final Network mUpstreamNetwork;

    public LocalNetworkInfo(Network upstreamNetwork) {
        this.mUpstreamNetwork = upstreamNetwork;
    }

    public Network getUpstreamNetwork() {
        return this.mUpstreamNetwork;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mUpstreamNetwork, flags);
    }

    public String toString() {
        return "LocalNetworkInfo { upstream=" + this.mUpstreamNetwork + " }";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private Network mUpstreamNetwork;

        public Builder setUpstreamNetwork(Network network) {
            this.mUpstreamNetwork = network;
            return this;
        }

        public LocalNetworkInfo build() {
            return new LocalNetworkInfo(this.mUpstreamNetwork);
        }
    }
}
