package android.nearby;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class FastPairDevice extends NearbyDevice implements Parcelable {
    public static final Parcelable.Creator<FastPairDevice> CREATOR = new Parcelable.Creator<FastPairDevice>() { // from class: android.nearby.FastPairDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FastPairDevice createFromParcel(Parcel in) {
            Builder builder = new Builder();
            if (in.readInt() == 1) {
                builder.setName(in.readString());
            }
            int size = in.readInt();
            for (int i = 0; i < size; i++) {
                builder.addMedium(in.readInt());
            }
            int i2 = in.readInt();
            builder.setRssi(i2);
            builder.setTxPower(in.readInt());
            if (in.readInt() == 1) {
                builder.setModelId(in.readString());
            }
            builder.setBluetoothAddress(in.readString());
            if (in.readInt() == 1) {
                int dataLength = in.readInt();
                byte[] data = new byte[dataLength];
                in.readByteArray(data);
                builder.setData(data);
            }
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FastPairDevice[] newArray(int size) {
            return new FastPairDevice[size];
        }
    };
    private final String mBluetoothAddress;
    private final byte[] mData;
    private final String mModelId;
    private int mTxPower;

    public FastPairDevice(String name, List<Integer> mediums, int rssi, int txPower, String modelId, String bluetoothAddress, byte[] data) {
        super(name, mediums, rssi);
        this.mTxPower = txPower;
        this.mModelId = modelId;
        this.mBluetoothAddress = bluetoothAddress;
        this.mData = data;
    }

    public int getTxPower() {
        return this.mTxPower;
    }

    public String getModelId() {
        return this.mModelId;
    }

    public String getBluetoothAddress() {
        return this.mBluetoothAddress;
    }

    public byte[] getData() {
        return this.mData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.nearby.NearbyDevice
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FastPairDevice [");
        String name = getName();
        if (getName() != null && !name.isEmpty()) {
            stringBuilder.append("name=").append(name).append(", ");
        }
        stringBuilder.append("medium={");
        Iterator<Integer> it = getMediums().iterator();
        while (it.hasNext()) {
            int medium = it.next().intValue();
            stringBuilder.append(mediumToString(medium));
        }
        stringBuilder.append("} rssi=").append(getRssi());
        stringBuilder.append(" txPower=").append(this.mTxPower);
        stringBuilder.append(" modelId=").append(this.mModelId);
        stringBuilder.append(" bluetoothAddress=").append(this.mBluetoothAddress);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override // android.nearby.NearbyDevice
    public boolean equals(Object other) {
        if (!(other instanceof FastPairDevice)) {
            return false;
        }
        FastPairDevice otherDevice = (FastPairDevice) other;
        return super.equals(other) && this.mTxPower == otherDevice.mTxPower && Objects.equals(this.mModelId, otherDevice.mModelId) && Objects.equals(this.mBluetoothAddress, otherDevice.mBluetoothAddress) && Arrays.equals(this.mData, otherDevice.mData);
    }

    @Override // android.nearby.NearbyDevice
    public int hashCode() {
        return Objects.hash(getName(), getMediums(), Integer.valueOf(getRssi()), Integer.valueOf(this.mTxPower), this.mModelId, this.mBluetoothAddress, Integer.valueOf(Arrays.hashCode(this.mData)));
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
        dest.writeInt(this.mTxPower);
        dest.writeInt(this.mModelId == null ? 0 : 1);
        if (this.mModelId != null) {
            dest.writeString(this.mModelId);
        }
        dest.writeString(this.mBluetoothAddress);
        dest.writeInt(this.mData != null ? 1 : 0);
        if (this.mData != null) {
            dest.writeInt(this.mData.length);
            dest.writeByteArray(this.mData);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private String mBluetoothAddress;
        private byte[] mData;
        private final List<Integer> mMediums = new ArrayList();
        private String mModelId;
        private String mName;
        private int mRssi;
        private int mTxPower;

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

        public Builder setTxPower(int txPower) {
            this.mTxPower = txPower;
            return this;
        }

        public Builder setModelId(String modelId) {
            this.mModelId = modelId;
            return this;
        }

        public Builder setBluetoothAddress(String bluetoothAddress) {
            Objects.requireNonNull(bluetoothAddress);
            this.mBluetoothAddress = bluetoothAddress;
            return this;
        }

        public Builder setData(byte[] data) {
            this.mData = data;
            return this;
        }

        public FastPairDevice build() {
            return new FastPairDevice(this.mName, this.mMediums, this.mRssi, this.mTxPower, this.mModelId, this.mBluetoothAddress, this.mData);
        }
    }
}
