package android.nearby;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NearbyDeviceParcelable implements Parcelable {
    public static final Parcelable.Creator<NearbyDeviceParcelable> CREATOR = new Parcelable.Creator<NearbyDeviceParcelable>() { // from class: android.nearby.NearbyDeviceParcelable.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NearbyDeviceParcelable createFromParcel(Parcel in) {
            Builder builder = new Builder();
            builder.setDeviceId(in.readLong());
            builder.setScanType(in.readInt());
            if (in.readInt() == 1) {
                builder.setName(in.readString());
            }
            builder.setMedium(in.readInt());
            builder.setTxPower(in.readInt());
            builder.setRssi(in.readInt());
            builder.setAction(in.readInt());
            builder.setPublicCredential((PublicCredential) in.readParcelable(PublicCredential.class.getClassLoader(), PublicCredential.class));
            if (in.readInt() == 1) {
                builder.setFastPairModelId(in.readString());
            }
            if (in.readInt() == 1) {
                builder.setBluetoothAddress(in.readString());
            }
            if (in.readInt() == 1) {
                int dataLength = in.readInt();
                byte[] data = new byte[dataLength];
                in.readByteArray(data);
                builder.setData(data);
            }
            int dataLength2 = in.readInt();
            if (dataLength2 == 1) {
                int saltLength = in.readInt();
                byte[] salt = new byte[saltLength];
                in.readByteArray(salt);
                builder.setData(salt);
            }
            int saltLength2 = in.readInt();
            if (saltLength2 == 1) {
                builder.setPresenceDevice((PresenceDevice) in.readParcelable(PresenceDevice.class.getClassLoader(), PresenceDevice.class));
            }
            if (in.readInt() == 1) {
                int encryptionKeyTagLength = in.readInt();
                byte[] keyTag = new byte[encryptionKeyTagLength];
                in.readByteArray(keyTag);
                builder.setData(keyTag);
            }
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NearbyDeviceParcelable[] newArray(int size) {
            return new NearbyDeviceParcelable[size];
        }
    };
    private final int mAction;
    private final String mBluetoothAddress;
    private final byte[] mData;
    private final long mDeviceId;
    private final byte[] mEncryptionKeyTag;
    private final String mFastPairModelId;
    private final int mMedium;
    private final String mName;
    private final PresenceDevice mPresenceDevice;
    private final PublicCredential mPublicCredential;
    private final int mRssi;
    private final byte[] mSalt;
    int mScanType;
    private final int mTxPower;

    private NearbyDeviceParcelable(long deviceId, int scanType, String name, int medium, int TxPower, int rssi, int action, PublicCredential publicCredential, String fastPairModelId, String bluetoothAddress, byte[] data, byte[] salt, PresenceDevice presenceDevice, byte[] encryptionKeyTag) {
        this.mDeviceId = deviceId;
        this.mScanType = scanType;
        this.mName = name;
        this.mMedium = medium;
        this.mTxPower = TxPower;
        this.mRssi = rssi;
        this.mAction = action;
        this.mPublicCredential = publicCredential;
        this.mFastPairModelId = fastPairModelId;
        this.mBluetoothAddress = bluetoothAddress;
        this.mData = data;
        this.mSalt = salt;
        this.mPresenceDevice = presenceDevice;
        this.mEncryptionKeyTag = encryptionKeyTag;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mDeviceId);
        dest.writeInt(this.mScanType);
        dest.writeInt(this.mName == null ? 0 : 1);
        if (this.mName != null) {
            dest.writeString(this.mName);
        }
        dest.writeInt(this.mMedium);
        dest.writeInt(this.mTxPower);
        dest.writeInt(this.mRssi);
        dest.writeInt(this.mAction);
        dest.writeParcelable(this.mPublicCredential, flags);
        dest.writeInt(this.mFastPairModelId == null ? 0 : 1);
        if (this.mFastPairModelId != null) {
            dest.writeString(this.mFastPairModelId);
        }
        dest.writeInt(this.mBluetoothAddress == null ? 0 : 1);
        if (this.mBluetoothAddress != null) {
            dest.writeString(this.mBluetoothAddress);
        }
        dest.writeInt(this.mData == null ? 0 : 1);
        if (this.mData != null) {
            dest.writeInt(this.mData.length);
            dest.writeByteArray(this.mData);
        }
        dest.writeInt(this.mSalt == null ? 0 : 1);
        if (this.mSalt != null) {
            dest.writeInt(this.mSalt.length);
            dest.writeByteArray(this.mSalt);
        }
        dest.writeInt(this.mPresenceDevice == null ? 0 : 1);
        if (this.mPresenceDevice != null) {
            dest.writeParcelable(this.mPresenceDevice, 0);
        }
        dest.writeInt(this.mEncryptionKeyTag == null ? 0 : 1);
        if (this.mEncryptionKeyTag != null) {
            dest.writeInt(this.mEncryptionKeyTag.length);
            dest.writeByteArray(this.mEncryptionKeyTag);
        }
    }

    public String toString() {
        return "NearbyDeviceParcelable[deviceId=" + this.mDeviceId + ", scanType=" + this.mScanType + ", name=" + this.mName + ", medium=" + NearbyDevice.mediumToString(this.mMedium) + ", txPower=" + this.mTxPower + ", rssi=" + this.mRssi + ", action=" + this.mAction + ", bluetoothAddress=" + this.mBluetoothAddress + ", fastPairModelId=" + this.mFastPairModelId + ", data=" + Arrays.toString(this.mData) + ", salt=" + Arrays.toString(this.mSalt) + "]";
    }

    public boolean equals(Object other) {
        if (!(other instanceof NearbyDeviceParcelable)) {
            return false;
        }
        NearbyDeviceParcelable otherNearbyDeviceParcelable = (NearbyDeviceParcelable) other;
        return this.mDeviceId == otherNearbyDeviceParcelable.mDeviceId && this.mScanType == otherNearbyDeviceParcelable.mScanType && Objects.equals(this.mName, otherNearbyDeviceParcelable.mName) && this.mMedium == otherNearbyDeviceParcelable.mMedium && this.mTxPower == otherNearbyDeviceParcelable.mTxPower && this.mRssi == otherNearbyDeviceParcelable.mRssi && this.mAction == otherNearbyDeviceParcelable.mAction && Objects.equals(this.mPublicCredential, otherNearbyDeviceParcelable.mPublicCredential) && Objects.equals(this.mBluetoothAddress, otherNearbyDeviceParcelable.mBluetoothAddress) && Objects.equals(this.mFastPairModelId, otherNearbyDeviceParcelable.mFastPairModelId) && Arrays.equals(this.mData, otherNearbyDeviceParcelable.mData) && Arrays.equals(this.mSalt, otherNearbyDeviceParcelable.mSalt) && Objects.equals(this.mPresenceDevice, otherNearbyDeviceParcelable.mPresenceDevice) && Arrays.equals(this.mEncryptionKeyTag, otherNearbyDeviceParcelable.mEncryptionKeyTag);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mDeviceId), Integer.valueOf(this.mScanType), this.mName, Integer.valueOf(this.mMedium), Integer.valueOf(this.mRssi), Integer.valueOf(this.mAction), Integer.valueOf(this.mPublicCredential.hashCode()), this.mBluetoothAddress, this.mFastPairModelId, Integer.valueOf(Arrays.hashCode(this.mData)), Integer.valueOf(Arrays.hashCode(this.mSalt)), this.mPresenceDevice, Integer.valueOf(Arrays.hashCode(this.mEncryptionKeyTag)));
    }

    public long getDeviceId() {
        return this.mDeviceId;
    }

    public int getScanType() {
        return this.mScanType;
    }

    public String getName() {
        return this.mName;
    }

    public int getMedium() {
        return this.mMedium;
    }

    public int getTxPower() {
        return this.mTxPower;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public int getAction() {
        return this.mAction;
    }

    public PublicCredential getPublicCredential() {
        return this.mPublicCredential;
    }

    public String getFastPairModelId() {
        return this.mFastPairModelId;
    }

    public String getBluetoothAddress() {
        return this.mBluetoothAddress;
    }

    public byte[] getData() {
        return this.mData;
    }

    public byte[] getSalt() {
        return this.mSalt;
    }

    public PresenceDevice getPresenceDevice() {
        return this.mPresenceDevice;
    }

    public byte[] getEncryptionKeyTag() {
        return this.mEncryptionKeyTag;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private int mAction;
        private String mBluetoothAddress;
        private byte[] mData;
        private long mDeviceId = -1;
        private byte[] mEncryptionKeyTag;
        private String mFastPairModelId;
        private int mMedium;
        private String mName;
        private PresenceDevice mPresenceDevice;
        private PublicCredential mPublicCredential;
        private int mRssi;
        private byte[] mSalt;
        int mScanType;
        private int mTxPower;

        public Builder setDeviceId(long deviceId) {
            this.mDeviceId = deviceId;
            return this;
        }

        public Builder setScanType(int scanType) {
            this.mScanType = scanType;
            return this;
        }

        public Builder setName(String name) {
            this.mName = name;
            return this;
        }

        public Builder setMedium(int medium) {
            this.mMedium = medium;
            return this;
        }

        public Builder setTxPower(int txPower) {
            this.mTxPower = txPower;
            return this;
        }

        public Builder setRssi(int rssi) {
            this.mRssi = rssi;
            return this;
        }

        public Builder setAction(int action) {
            this.mAction = action;
            return this;
        }

        public Builder setPublicCredential(PublicCredential publicCredential) {
            this.mPublicCredential = publicCredential;
            return this;
        }

        public Builder setFastPairModelId(String fastPairModelId) {
            this.mFastPairModelId = fastPairModelId;
            return this;
        }

        public Builder setBluetoothAddress(String bluetoothAddress) {
            this.mBluetoothAddress = bluetoothAddress;
            return this;
        }

        public Builder setData(byte[] data) {
            this.mData = data;
            return this;
        }

        public Builder setEncryptionKeyTag(byte[] encryptionKeyTag) {
            this.mEncryptionKeyTag = encryptionKeyTag;
            return this;
        }

        public Builder setSalt(byte[] salt) {
            this.mSalt = salt;
            return this;
        }

        public Builder setPresenceDevice(PresenceDevice presenceDevice) {
            this.mPresenceDevice = presenceDevice;
            return this;
        }

        public NearbyDeviceParcelable build() {
            return new NearbyDeviceParcelable(this.mDeviceId, this.mScanType, this.mName, this.mMedium, this.mTxPower, this.mRssi, this.mAction, this.mPublicCredential, this.mFastPairModelId, this.mBluetoothAddress, this.mData, this.mSalt, this.mPresenceDevice, this.mEncryptionKeyTag);
        }
    }
}
