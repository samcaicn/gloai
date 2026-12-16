package android.net.connectivity.android.net.nsd;

import android.net.nsd.NsdServiceInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class AdvertisingRequest implements Parcelable {
    public static final Parcelable.Creator<AdvertisingRequest> CREATOR = new Parcelable.Creator<AdvertisingRequest>() { // from class: android.net.connectivity.android.net.nsd.AdvertisingRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertisingRequest createFromParcel(Parcel in) {
            NsdServiceInfo serviceInfo = (NsdServiceInfo) in.readParcelable(NsdServiceInfo.class.getClassLoader(), NsdServiceInfo.class);
            int protocolType = in.readInt();
            long advertiseConfig = in.readLong();
            long ttlSeconds = in.readLong();
            Duration ttl = ttlSeconds < 0 ? null : Duration.ofSeconds(ttlSeconds);
            return new AdvertisingRequest(serviceInfo, protocolType, advertiseConfig, ttl);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertisingRequest[] newArray(int size) {
            return new AdvertisingRequest[size];
        }
    };
    public static final long NSD_ADVERTISING_UPDATE_ONLY = 1;
    private final long mAdvertisingConfig;
    private final int mProtocolType;
    private final NsdServiceInfo mServiceInfo;
    private final Duration mTtl;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    @interface AdvertisingConfig {
    }

    private AdvertisingRequest(NsdServiceInfo serviceInfo, int protocolType, long advertisingConfig, Duration ttl) {
        this.mServiceInfo = serviceInfo;
        this.mProtocolType = protocolType;
        this.mAdvertisingConfig = advertisingConfig;
        this.mTtl = ttl;
    }

    public NsdServiceInfo getServiceInfo() {
        return this.mServiceInfo;
    }

    public int getProtocolType() {
        return this.mProtocolType;
    }

    public long getAdvertisingConfig() {
        return this.mAdvertisingConfig;
    }

    public Duration getTtl() {
        return this.mTtl;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("serviceInfo: ").append(this.mServiceInfo).append(", protocolType: ").append(this.mProtocolType).append(", advertisingConfig: ").append(this.mAdvertisingConfig).append(", ttl: ").append(this.mTtl);
        return sb.toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvertisingRequest)) {
            return false;
        }
        AdvertisingRequest otherRequest = (AdvertisingRequest) other;
        return this.mServiceInfo.equals(otherRequest.mServiceInfo) && this.mProtocolType == otherRequest.mProtocolType && this.mAdvertisingConfig == otherRequest.mAdvertisingConfig && Objects.equals(this.mTtl, otherRequest.mTtl);
    }

    public int hashCode() {
        return Objects.hash(this.mServiceInfo, Integer.valueOf(this.mProtocolType), Long.valueOf(this.mAdvertisingConfig), this.mTtl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mServiceInfo, flags);
        dest.writeInt(this.mProtocolType);
        dest.writeLong(this.mAdvertisingConfig);
        dest.writeLong(this.mTtl == null ? -1L : this.mTtl.getSeconds());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private long mAdvertisingConfig;
        private final int mProtocolType;
        private final NsdServiceInfo mServiceInfo;
        private Duration mTtl;

        public Builder(NsdServiceInfo serviceInfo, int protocolType) {
            this.mServiceInfo = serviceInfo;
            this.mProtocolType = protocolType;
        }

        public Builder setAdvertisingConfig(long advertisingConfigFlags) {
            this.mAdvertisingConfig = advertisingConfigFlags;
            return this;
        }

        public Builder setTtl(Duration ttl) {
            if (ttl == null) {
                this.mTtl = null;
                return this;
            }
            long ttlSeconds = ttl.getSeconds();
            if (ttlSeconds < 0 || ttlSeconds > 4294967295L) {
                throw new IllegalArgumentException("ttlSeconds exceeds the allowed range (value = " + ttlSeconds + ", allowedRanged = [0, 0xffffffffL])");
            }
            this.mTtl = Duration.ofSeconds(ttlSeconds);
            return this;
        }

        public AdvertisingRequest build() {
            return new AdvertisingRequest(this.mServiceInfo, this.mProtocolType, this.mAdvertisingConfig, this.mTtl);
        }
    }
}
