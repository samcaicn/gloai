package android.bluetooth.le;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class AdvertiseSettings implements Parcelable {
    public static final int ADVERTISE_MODE_BALANCED = 1;
    public static final int ADVERTISE_MODE_LOW_LATENCY = 2;
    public static final int ADVERTISE_MODE_LOW_POWER = 0;
    public static final int ADVERTISE_MODE_ULTRA_LOW_LATENCY = 3;
    public static final int ADVERTISE_TX_POWER_HIGH = 3;
    public static final int ADVERTISE_TX_POWER_LOW = 1;
    public static final int ADVERTISE_TX_POWER_MEDIUM = 2;
    public static final int ADVERTISE_TX_POWER_MINIMUM = 4;
    public static final int ADVERTISE_TX_POWER_ULTRA_LOW = 0;
    private static final int LIMITED_ADVERTISING_MAX_MILLIS = 180000;
    private final boolean mAdvertiseConnectable;
    private final boolean mAdvertiseDiscoverable;
    private final int mAdvertiseMode;
    private final int mAdvertiseTimeoutMillis;
    private final int mAdvertiseTxPowerLevel;
    private boolean mIsSenselessAdv;
    private final int mOwnAddressType;
    private static final String TAG = AdvertiseSettings.class.getSimpleName();
    public static final Parcelable.Creator<AdvertiseSettings> CREATOR = new Parcelable.Creator<AdvertiseSettings>() { // from class: android.bluetooth.le.AdvertiseSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertiseSettings[] newArray(int size) {
            return new AdvertiseSettings[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertiseSettings createFromParcel(Parcel in) {
            return new AdvertiseSettings(in);
        }
    };

    private AdvertiseSettings(int advertiseMode, int advertiseTxPowerLevel, boolean advertiseConnectable, boolean discoverable, int advertiseTimeout, int ownAddressType, boolean isSenselessAdv) {
        this.mAdvertiseMode = advertiseMode;
        this.mAdvertiseTxPowerLevel = advertiseTxPowerLevel;
        this.mAdvertiseConnectable = advertiseConnectable;
        this.mAdvertiseDiscoverable = discoverable;
        this.mAdvertiseTimeoutMillis = advertiseTimeout;
        this.mOwnAddressType = ownAddressType;
        this.mIsSenselessAdv = isSenselessAdv;
    }

    private AdvertiseSettings(Parcel in) {
        this.mAdvertiseMode = in.readInt();
        this.mAdvertiseTxPowerLevel = in.readInt();
        this.mAdvertiseConnectable = in.readInt() != 0;
        this.mAdvertiseTimeoutMillis = in.readInt();
        this.mOwnAddressType = in.readInt();
        this.mAdvertiseDiscoverable = in.readInt() != 0;
        this.mIsSenselessAdv = in.readInt() != 0;
    }

    public int getMode() {
        return this.mAdvertiseMode;
    }

    public int getTxPowerLevel() {
        return this.mAdvertiseTxPowerLevel;
    }

    public boolean isConnectable() {
        return this.mAdvertiseConnectable;
    }

    public boolean isDiscoverable() {
        return this.mAdvertiseDiscoverable;
    }

    public int getTimeout() {
        return this.mAdvertiseTimeoutMillis;
    }

    @SystemApi
    public int getOwnAddressType() {
        return this.mOwnAddressType;
    }

    public void setIsSenselessAdv(boolean senseless) {
        this.mIsSenselessAdv = senseless;
    }

    public boolean isSenselessAdv() {
        return this.mIsSenselessAdv;
    }

    public String toString() {
        return "Settings [mAdvertiseMode=" + this.mAdvertiseMode + ", mAdvertiseTxPowerLevel=" + this.mAdvertiseTxPowerLevel + ", mAdvertiseConnectable=" + this.mAdvertiseConnectable + ", mAdvertiseDiscoverable=" + this.mAdvertiseDiscoverable + ", mAdvertiseTimeoutMillis=" + this.mAdvertiseTimeoutMillis + ", mOwnAddressType=" + this.mOwnAddressType + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mAdvertiseMode);
        parcel.writeInt(this.mAdvertiseTxPowerLevel);
        parcel.writeInt(this.mAdvertiseConnectable ? 1 : 0);
        parcel.writeInt(this.mAdvertiseTimeoutMillis);
        parcel.writeInt(this.mOwnAddressType);
        parcel.writeInt(this.mAdvertiseDiscoverable ? 1 : 0);
        parcel.writeInt(this.mIsSenselessAdv ? 1 : 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private int mMode = 0;
        private int mTxPowerLevel = 2;
        private int mTimeoutMillis = 0;
        private boolean mConnectable = true;
        private boolean mDiscoverable = true;
        private int mOwnAddressType = -1;

        public Builder setAdvertiseMode(int advertiseMode) {
            if (advertiseMode < 0 || advertiseMode > 3) {
                throw new IllegalArgumentException("unknown mode " + advertiseMode);
            }
            this.mMode = advertiseMode;
            return this;
        }

        public Builder setTxPowerLevel(int txPowerLevel) {
            if (txPowerLevel < 0 || txPowerLevel > 4) {
                throw new IllegalArgumentException("unknown tx power level " + txPowerLevel);
            }
            Log.d(AdvertiseSettings.TAG, "setTxPowerLevel: " + txPowerLevel);
            this.mTxPowerLevel = txPowerLevel;
            return this;
        }

        public Builder setConnectable(boolean connectable) {
            this.mConnectable = connectable;
            return this;
        }

        public Builder setDiscoverable(boolean discoverable) {
            this.mDiscoverable = discoverable;
            return this;
        }

        public Builder setTimeout(int timeoutMillis) {
            if (timeoutMillis < 0 || timeoutMillis > AdvertiseSettings.LIMITED_ADVERTISING_MAX_MILLIS) {
                throw new IllegalArgumentException("timeoutMillis invalid (must be 0-180000 milliseconds)");
            }
            this.mTimeoutMillis = timeoutMillis;
            return this;
        }

        @SystemApi
        public Builder setOwnAddressType(int ownAddressType) {
            if ((ownAddressType < -1 || ownAddressType > 2) && ownAddressType != 254) {
                throw new IllegalArgumentException("unknown address type " + ownAddressType);
            }
            this.mOwnAddressType = ownAddressType;
            return this;
        }

        public AdvertiseSettings build() {
            return new AdvertiseSettings(this.mMode, this.mTxPowerLevel, this.mConnectable, this.mDiscoverable, this.mTimeoutMillis, this.mOwnAddressType, false);
        }
    }
}
