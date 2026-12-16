package android.nearby;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class PresenceDevice extends NearbyDevice implements Parcelable {
    public static final Parcelable.Creator<PresenceDevice> CREATOR = new Parcelable.Creator<PresenceDevice>() { // from class: android.nearby.PresenceDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PresenceDevice createFromParcel(Parcel in) {
            String name = in.readInt() == 1 ? in.readString() : null;
            int size = in.readInt();
            List<Integer> mediums = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                mediums.add(Integer.valueOf(in.readInt()));
            }
            int rssi = in.readInt();
            byte[] salt = new byte[in.readInt()];
            in.readByteArray(salt);
            byte[] secretId = new byte[in.readInt()];
            in.readByteArray(secretId);
            byte[] encryptedIdentity = new byte[in.readInt()];
            in.readByteArray(encryptedIdentity);
            String deviceId = in.readString();
            int deviceType = in.readInt();
            String deviceImageUrl = null;
            if (in.readInt() == 1) {
                deviceImageUrl = in.readString();
            }
            long discoveryTimeMillis = in.readLong();
            int dataElementSize = in.readInt();
            List<DataElement> dataElements = new ArrayList<>();
            int i2 = 0;
            while (i2 < dataElementSize) {
                dataElements.add((DataElement) in.readParcelable(DataElement.class.getClassLoader(), DataElement.class));
                i2++;
                dataElementSize = dataElementSize;
                size = size;
            }
            Builder builder = new Builder(deviceId, salt, secretId, encryptedIdentity).setName(name).setRssi(rssi).setDeviceType(deviceType).setDeviceImageUrl(deviceImageUrl).setDiscoveryTimestampMillis(discoveryTimeMillis);
            for (int i3 = 0; i3 < mediums.size(); i3++) {
                builder.addMedium(mediums.get(i3).intValue());
            }
            for (int i4 = 0; i4 < dataElements.size(); i4++) {
                builder.addExtendedProperty(dataElements.get(i4));
            }
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PresenceDevice[] newArray(int size) {
            return new PresenceDevice[size];
        }
    };
    private final String mDeviceId;
    private final String mDeviceImageUrl;
    private final int mDeviceType;
    private final long mDiscoveryTimestampMillis;
    private final byte[] mEncryptedIdentity;
    private final List<DataElement> mExtendedProperties;
    private final byte[] mSalt;
    private final byte[] mSecretId;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface DeviceType {
        public static final int DISPLAY = 3;
        public static final int LAPTOP = 4;
        public static final int PHONE = 1;
        public static final int TABLET = 2;
        public static final int TV = 5;
        public static final int UNKNOWN = 0;
        public static final int WATCH = 6;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public byte[] getSalt() {
        return this.mSalt;
    }

    public byte[] getSecretId() {
        return this.mSecretId;
    }

    public byte[] getEncryptedIdentity() {
        return this.mEncryptedIdentity;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public String getDeviceImageUrl() {
        return this.mDeviceImageUrl;
    }

    public long getDiscoveryTimestampMillis() {
        return this.mDiscoveryTimestampMillis;
    }

    public List<DataElement> getExtendedProperties() {
        return this.mExtendedProperties;
    }

    @Override // android.nearby.NearbyDevice
    public boolean equals(Object other) {
        if (other instanceof PresenceDevice) {
            PresenceDevice otherDevice = (PresenceDevice) other;
            return super.equals(otherDevice) && Arrays.equals(this.mSalt, otherDevice.mSalt) && Arrays.equals(this.mSecretId, otherDevice.mSecretId) && Arrays.equals(this.mEncryptedIdentity, otherDevice.mEncryptedIdentity) && Objects.equals(this.mDeviceId, otherDevice.mDeviceId) && this.mDeviceType == otherDevice.mDeviceType && Objects.equals(this.mDeviceImageUrl, otherDevice.mDeviceImageUrl) && this.mDiscoveryTimestampMillis == otherDevice.mDiscoveryTimestampMillis && Objects.equals(this.mExtendedProperties, otherDevice.mExtendedProperties);
        }
        return false;
    }

    @Override // android.nearby.NearbyDevice
    public int hashCode() {
        return Objects.hash(getName(), getMediums(), Integer.valueOf(getRssi()), Integer.valueOf(Arrays.hashCode(this.mSalt)), Integer.valueOf(Arrays.hashCode(this.mSecretId)), Integer.valueOf(Arrays.hashCode(this.mEncryptedIdentity)), this.mDeviceId, Integer.valueOf(this.mDeviceType), this.mDeviceImageUrl, Long.valueOf(this.mDiscoveryTimestampMillis), this.mExtendedProperties);
    }

    private PresenceDevice(String deviceName, List<Integer> mMediums, int rssi, String deviceId, byte[] salt, byte[] secretId, byte[] encryptedIdentity, int deviceType, String deviceImageUrl, long discoveryTimestampMillis, List<DataElement> extendedProperties) {
        super(deviceName, mMediums, rssi);
        this.mDeviceId = deviceId;
        this.mSalt = salt;
        this.mSecretId = secretId;
        this.mEncryptedIdentity = encryptedIdentity;
        this.mDeviceType = deviceType;
        this.mDeviceImageUrl = deviceImageUrl;
        this.mDiscoveryTimestampMillis = discoveryTimestampMillis;
        this.mExtendedProperties = extendedProperties;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        String name = getName();
        dest.writeInt(name == null ? 0 : 1);
        if (name != null) {
            dest.writeString(name);
        }
        List<Integer> mediums = getMediums();
        dest.writeInt(mediums.size());
        Iterator<Integer> it = mediums.iterator();
        while (it.hasNext()) {
            int medium = it.next().intValue();
            dest.writeInt(medium);
        }
        dest.writeInt(getRssi());
        dest.writeInt(this.mSalt.length);
        dest.writeByteArray(this.mSalt);
        dest.writeInt(this.mSecretId.length);
        dest.writeByteArray(this.mSecretId);
        dest.writeInt(this.mEncryptedIdentity.length);
        dest.writeByteArray(this.mEncryptedIdentity);
        dest.writeString(this.mDeviceId);
        dest.writeInt(this.mDeviceType);
        dest.writeInt(this.mDeviceImageUrl == null ? 0 : 1);
        if (this.mDeviceImageUrl != null) {
            dest.writeString(this.mDeviceImageUrl);
        }
        dest.writeLong(this.mDiscoveryTimestampMillis);
        dest.writeInt(this.mExtendedProperties.size());
        for (DataElement dataElement : this.mExtendedProperties) {
            dest.writeParcelable(dataElement, 0);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private final String mDeviceId;
        private String mDeviceImageUrl;
        private int mDeviceType;
        private long mDiscoveryTimestampMillis;
        private final byte[] mEncryptedIdentity;
        private final List<DataElement> mExtendedProperties;
        private final List<Integer> mMediums;
        private String mName;
        private int mRssi;
        private final byte[] mSalt;
        private final byte[] mSecretId;

        public Builder(String deviceId, byte[] salt, byte[] secretId, byte[] encryptedIdentity) {
            Objects.requireNonNull(deviceId);
            Objects.requireNonNull(salt);
            Objects.requireNonNull(secretId);
            Objects.requireNonNull(encryptedIdentity);
            this.mDeviceId = deviceId;
            this.mSalt = salt;
            this.mSecretId = secretId;
            this.mEncryptedIdentity = encryptedIdentity;
            this.mMediums = new ArrayList();
            this.mExtendedProperties = new ArrayList();
            this.mRssi = BroadcastRequest.UNKNOWN_TX_POWER;
        }

        public Builder setName(String name) {
            this.mName = name;
            return this;
        }

        public Builder addMedium(int medium) {
            this.mMediums.add(Integer.valueOf(medium));
            return this;
        }

        public Builder setRssi(int rssi) {
            this.mRssi = rssi;
            return this;
        }

        public Builder setDeviceType(int deviceType) {
            this.mDeviceType = deviceType;
            return this;
        }

        public Builder setDeviceImageUrl(String deviceImageUrl) {
            this.mDeviceImageUrl = deviceImageUrl;
            return this;
        }

        public Builder setDiscoveryTimestampMillis(long discoveryTimestampMillis) {
            this.mDiscoveryTimestampMillis = discoveryTimestampMillis;
            return this;
        }

        public Builder addExtendedProperty(DataElement dataElement) {
            Objects.requireNonNull(dataElement);
            this.mExtendedProperties.add(dataElement);
            return this;
        }

        public PresenceDevice build() {
            return new PresenceDevice(this.mName, this.mMediums, this.mRssi, this.mDeviceId, this.mSalt, this.mSecretId, this.mEncryptedIdentity, this.mDeviceType, this.mDeviceImageUrl, this.mDiscoveryTimestampMillis, this.mExtendedProperties);
        }
    }
}
