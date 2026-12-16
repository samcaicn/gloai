package android.bluetooth.le;

import android.annotation.SystemApi;
import android.app.ActivityThread;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class AdvertisingSetParameters implements Parcelable {

    @SystemApi
    public static final int ADDRESS_TYPE_DEFAULT = -1;

    @SystemApi
    public static final int ADDRESS_TYPE_PUBLIC = 0;

    @SystemApi
    public static final int ADDRESS_TYPE_RANDOM = 1;

    @SystemApi
    public static final int ADDRESS_TYPE_RANDOM_NON_RESOLVABLE = 2;
    static final int ADDRESS_TYPE_SENSELESS_RANDOM = 254;
    public static final Parcelable.Creator<AdvertisingSetParameters> CREATOR = new Parcelable.Creator<AdvertisingSetParameters>() { // from class: android.bluetooth.le.AdvertisingSetParameters.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertisingSetParameters[] newArray(int size) {
            return new AdvertisingSetParameters[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertisingSetParameters createFromParcel(Parcel in) {
            return new AdvertisingSetParameters(in);
        }
    };
    public static final int INTERVAL_HIGH = 1600;
    public static final int INTERVAL_LOW = 160;
    public static final int INTERVAL_MAX = 16777215;
    public static final int INTERVAL_MEDIUM = 400;
    public static final int INTERVAL_MIN = 160;
    private static final int INTERVAL_MIN_INTERNAL = 32;
    public static final int TX_POWER_HIGH = 1;
    public static final int TX_POWER_LOW = -15;
    public static final int TX_POWER_MAX = 1;
    public static final int TX_POWER_MEDIUM = -7;
    public static final int TX_POWER_MIN = -127;
    public static final int TX_POWER_ULTRA_LOW = -21;
    private final boolean mConnectable;
    private final boolean mDiscoverable;
    private final boolean mIncludeTxPower;
    private final int mInterval;
    private final boolean mIsAnonymous;
    private final boolean mIsLegacy;
    private boolean mIsSenselessAdv;
    private final int mOwnAddressType;
    private final int mPrimaryPhy;
    private final boolean mScannable;
    private final int mSecondaryPhy;
    private final int mTxPowerLevel;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AddressTypeStatus {
    }

    private AdvertisingSetParameters(boolean connectable, boolean discoverable, boolean scannable, boolean isLegacy, boolean isAnonymous, boolean includeTxPower, int primaryPhy, int secondaryPhy, int interval, int txPowerLevel, int ownAddressType, boolean isSenselessAdv) {
        this.mIsSenselessAdv = false;
        this.mConnectable = connectable;
        this.mDiscoverable = discoverable;
        this.mScannable = scannable;
        this.mIsLegacy = isLegacy;
        this.mIsAnonymous = isAnonymous;
        this.mIncludeTxPower = includeTxPower;
        this.mPrimaryPhy = primaryPhy;
        this.mSecondaryPhy = secondaryPhy;
        this.mInterval = interval;
        this.mTxPowerLevel = txPowerLevel;
        this.mOwnAddressType = ownAddressType;
        this.mIsSenselessAdv = isSenselessAdv;
    }

    private AdvertisingSetParameters(Parcel in) {
        this.mIsSenselessAdv = false;
        this.mConnectable = in.readInt() != 0;
        this.mScannable = in.readInt() != 0;
        this.mIsLegacy = in.readInt() != 0;
        this.mIsAnonymous = in.readInt() != 0;
        this.mIncludeTxPower = in.readInt() != 0;
        this.mPrimaryPhy = in.readInt();
        this.mSecondaryPhy = in.readInt();
        this.mInterval = in.readInt();
        this.mTxPowerLevel = in.readInt();
        this.mOwnAddressType = in.readInt();
        this.mDiscoverable = in.readInt() != 0;
        this.mIsSenselessAdv = in.readInt() != 0;
    }

    public boolean isConnectable() {
        return this.mConnectable;
    }

    public boolean isDiscoverable() {
        return this.mDiscoverable;
    }

    public boolean isScannable() {
        return this.mScannable;
    }

    public boolean isLegacy() {
        return this.mIsLegacy;
    }

    public boolean isAnonymous() {
        return this.mIsAnonymous;
    }

    public boolean isSenselessAdv() {
        return this.mIsSenselessAdv;
    }

    public void setIsSenselessAdv(boolean senseless) {
        this.mIsSenselessAdv = senseless;
    }

    public boolean includeTxPower() {
        return this.mIncludeTxPower;
    }

    public int getPrimaryPhy() {
        return this.mPrimaryPhy;
    }

    public int getSecondaryPhy() {
        return this.mSecondaryPhy;
    }

    public int getInterval() {
        return this.mInterval;
    }

    public int getTxPowerLevel() {
        return this.mTxPowerLevel;
    }

    @SystemApi
    public int getOwnAddressType() {
        return this.mOwnAddressType;
    }

    public String toString() {
        return "AdvertisingSetParameters [connectable=" + this.mConnectable + ", discoverable=" + this.mDiscoverable + ", isLegacy=" + this.mIsLegacy + ", isAnonymous=" + this.mIsAnonymous + ", includeTxPower=" + this.mIncludeTxPower + ", primaryPhy=" + this.mPrimaryPhy + ", secondaryPhy=" + this.mSecondaryPhy + ", interval=" + this.mInterval + ", txPowerLevel=" + this.mTxPowerLevel + ", ownAddressType=" + this.mOwnAddressType + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mConnectable ? 1 : 0);
        parcel.writeInt(this.mScannable ? 1 : 0);
        parcel.writeInt(this.mIsLegacy ? 1 : 0);
        parcel.writeInt(this.mIsAnonymous ? 1 : 0);
        parcel.writeInt(this.mIncludeTxPower ? 1 : 0);
        parcel.writeInt(this.mPrimaryPhy);
        parcel.writeInt(this.mSecondaryPhy);
        parcel.writeInt(this.mInterval);
        parcel.writeInt(this.mTxPowerLevel);
        parcel.writeInt(this.mOwnAddressType);
        parcel.writeInt(this.mDiscoverable ? 1 : 0);
        parcel.writeInt(this.mIsSenselessAdv ? 1 : 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private boolean mConnectable = false;
        private boolean mDiscoverable = true;
        private boolean mScannable = false;
        private boolean mIsLegacy = false;
        private boolean mIsAnonymous = false;
        private boolean mIncludeTxPower = false;
        private boolean mIsSenselessAdv = false;
        private int mPrimaryPhy = 1;
        private int mSecondaryPhy = 1;
        private int mInterval = 160;
        private int mTxPowerLevel = -7;
        private int mOwnAddressType = -1;

        public Builder setConnectable(boolean connectable) {
            this.mConnectable = connectable;
            return this;
        }

        public Builder setIsSenselessAdv(boolean senseless) {
            this.mIsSenselessAdv = senseless;
            return this;
        }

        public Builder setDiscoverable(boolean discoverable) {
            this.mDiscoverable = discoverable;
            return this;
        }

        public Builder setScannable(boolean scannable) {
            this.mScannable = scannable;
            return this;
        }

        public Builder setLegacyMode(boolean isLegacy) {
            this.mIsLegacy = isLegacy;
            return this;
        }

        public Builder setAnonymous(boolean isAnonymous) {
            this.mIsAnonymous = isAnonymous;
            return this;
        }

        public Builder setIncludeTxPower(boolean includeTxPower) {
            this.mIncludeTxPower = includeTxPower;
            return this;
        }

        public Builder setPrimaryPhy(int primaryPhy) {
            if (primaryPhy != 1 && primaryPhy != 3) {
                throw new IllegalArgumentException("bad primaryPhy " + primaryPhy);
            }
            this.mPrimaryPhy = primaryPhy;
            return this;
        }

        public Builder setSecondaryPhy(int secondaryPhy) {
            if (secondaryPhy != 1 && secondaryPhy != 2 && secondaryPhy != 3) {
                throw new IllegalArgumentException("bad secondaryPhy " + secondaryPhy);
            }
            this.mSecondaryPhy = secondaryPhy;
            return this;
        }

        public Builder setInterval(int interval) {
            if ((interval < 160 || interval > 16777215) && (!this.mIsSenselessAdv || interval < 32)) {
                throw new IllegalArgumentException("unknown interval " + interval);
            }
            this.mInterval = interval;
            return this;
        }

        public Builder setTxPowerLevel(int txPowerLevel) {
            String packageName = ActivityThread.currentPackageName();
            if (packageName != null && packageName.equals("com.android.bluetooth")) {
                if (txPowerLevel < -127 || txPowerLevel > 20) {
                    throw new IllegalArgumentException("invalid txPowerLevel " + txPowerLevel);
                }
            } else if (txPowerLevel < -127 || txPowerLevel > 1) {
                throw new IllegalArgumentException("unknown txPowerLevel " + txPowerLevel);
            }
            this.mTxPowerLevel = txPowerLevel;
            return this;
        }

        @SystemApi
        public Builder setOwnAddressType(int ownAddressType) {
            if ((ownAddressType < -1 || ownAddressType > 2) && (!this.mIsSenselessAdv || ownAddressType != 254)) {
                throw new IllegalArgumentException("unknown address type " + ownAddressType);
            }
            this.mOwnAddressType = ownAddressType;
            return this;
        }

        public AdvertisingSetParameters build() {
            if (this.mIsLegacy) {
                if (this.mIsAnonymous) {
                    throw new IllegalArgumentException("Legacy advertising can't be anonymous");
                }
                if (this.mConnectable && !this.mScannable) {
                    throw new IllegalStateException("Legacy advertisement can't be connectable and non-scannable");
                }
                if (this.mIncludeTxPower) {
                    throw new IllegalStateException("Legacy advertising can't include TX power level in header");
                }
            } else {
                if (this.mConnectable && this.mScannable) {
                    throw new IllegalStateException("Advertising can't be both connectable and scannable");
                }
                if (this.mIsAnonymous && this.mConnectable) {
                    throw new IllegalStateException("Advertising can't be both connectable and anonymous");
                }
            }
            return new AdvertisingSetParameters(this.mConnectable, this.mDiscoverable, this.mScannable, this.mIsLegacy, this.mIsAnonymous, this.mIncludeTxPower, this.mPrimaryPhy, this.mSecondaryPhy, this.mInterval, this.mTxPowerLevel, this.mOwnAddressType, this.mIsSenselessAdv);
        }
    }
}
