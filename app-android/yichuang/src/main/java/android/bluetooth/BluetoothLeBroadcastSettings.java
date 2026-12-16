package android.bluetooth;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeBroadcastSettings implements Parcelable {

    @SystemApi
    public static final Parcelable.Creator<BluetoothLeBroadcastSettings> CREATOR = new Parcelable.Creator<BluetoothLeBroadcastSettings>() { // from class: android.bluetooth.BluetoothLeBroadcastSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothLeBroadcastSettings createFromParcel(Parcel in) {
            Builder builder = new Builder();
            builder.setPublicBroadcast(in.readBoolean());
            builder.setBroadcastName(in.readString());
            int codeLen = in.readInt();
            byte[] broadcastCode = null;
            if (codeLen != -1) {
                broadcastCode = new byte[codeLen];
                if (codeLen >= 0) {
                    in.readByteArray(broadcastCode);
                }
            }
            builder.setBroadcastCode(broadcastCode);
            builder.setPublicBroadcastMetadata((BluetoothLeAudioContentMetadata) in.readTypedObject(BluetoothLeAudioContentMetadata.CREATOR));
            ArrayList<BluetoothLeBroadcastSubgroupSettings> arrayList = new ArrayList();
            in.readTypedList(arrayList, BluetoothLeBroadcastSubgroupSettings.CREATOR);
            for (BluetoothLeBroadcastSubgroupSettings setting : arrayList) {
                builder.addSubgroupSettings(setting);
            }
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothLeBroadcastSettings[] newArray(int size) {
            return new BluetoothLeBroadcastSettings[size];
        }
    };
    private final byte[] mBroadcastCode;
    private final String mBroadcastName;
    private final boolean mIsPublicBroadcast;
    private final BluetoothLeAudioContentMetadata mPublicBroadcastMetadata;
    private final List<BluetoothLeBroadcastSubgroupSettings> mSubgroupSettings;

    private BluetoothLeBroadcastSettings(boolean isPublicBroadcast, String broadcastName, byte[] broadcastCode, BluetoothLeAudioContentMetadata publicBroadcastMetadata, List<BluetoothLeBroadcastSubgroupSettings> subgroupSettings) {
        this.mIsPublicBroadcast = isPublicBroadcast;
        this.mBroadcastName = broadcastName;
        this.mBroadcastCode = broadcastCode;
        this.mPublicBroadcastMetadata = publicBroadcastMetadata;
        this.mSubgroupSettings = subgroupSettings;
    }

    public boolean equals(Object o) {
        if (!(o instanceof BluetoothLeBroadcastSettings)) {
            return false;
        }
        BluetoothLeBroadcastSettings other = (BluetoothLeBroadcastSettings) o;
        return this.mIsPublicBroadcast == other.isPublicBroadcast() && Objects.equals(this.mBroadcastName, other.getBroadcastName()) && Arrays.equals(this.mBroadcastCode, other.getBroadcastCode()) && Objects.equals(this.mPublicBroadcastMetadata, other.getPublicBroadcastMetadata()) && this.mSubgroupSettings.equals(other.getSubgroupSettings());
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mIsPublicBroadcast), this.mBroadcastName, Integer.valueOf(Arrays.hashCode(this.mBroadcastCode)), this.mPublicBroadcastMetadata, this.mSubgroupSettings);
    }

    @SystemApi
    public boolean isPublicBroadcast() {
        return this.mIsPublicBroadcast;
    }

    @SystemApi
    public String getBroadcastName() {
        return this.mBroadcastName;
    }

    @SystemApi
    public byte[] getBroadcastCode() {
        return this.mBroadcastCode;
    }

    @SystemApi
    public BluetoothLeAudioContentMetadata getPublicBroadcastMetadata() {
        return this.mPublicBroadcastMetadata;
    }

    @SystemApi
    public List<BluetoothLeBroadcastSubgroupSettings> getSubgroupSettings() {
        return this.mSubgroupSettings;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeBoolean(this.mIsPublicBroadcast);
        out.writeString(this.mBroadcastName);
        if (this.mBroadcastCode != null) {
            out.writeInt(this.mBroadcastCode.length);
            out.writeByteArray(this.mBroadcastCode);
        } else {
            out.writeInt(-1);
        }
        out.writeTypedObject(this.mPublicBroadcastMetadata, 0);
        out.writeTypedList(this.mSubgroupSettings);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private byte[] mBroadcastCode;
        private String mBroadcastName;
        private boolean mIsPublicBroadcast;
        private BluetoothLeAudioContentMetadata mPublicBroadcastMetadata;
        private List<BluetoothLeBroadcastSubgroupSettings> mSubgroupSettings;

        @SystemApi
        public Builder() {
            this.mIsPublicBroadcast = false;
            this.mBroadcastName = null;
            this.mBroadcastCode = null;
            this.mPublicBroadcastMetadata = null;
            this.mSubgroupSettings = new ArrayList();
        }

        @SystemApi
        public Builder(BluetoothLeBroadcastSettings original) {
            this.mIsPublicBroadcast = false;
            this.mBroadcastName = null;
            this.mBroadcastCode = null;
            this.mPublicBroadcastMetadata = null;
            this.mSubgroupSettings = new ArrayList();
            this.mIsPublicBroadcast = original.isPublicBroadcast();
            this.mBroadcastName = original.getBroadcastName();
            this.mBroadcastCode = original.getBroadcastCode();
            this.mPublicBroadcastMetadata = original.getPublicBroadcastMetadata();
            this.mSubgroupSettings = original.getSubgroupSettings();
        }

        @SystemApi
        public Builder setPublicBroadcast(boolean isPublicBroadcast) {
            this.mIsPublicBroadcast = isPublicBroadcast;
            return this;
        }

        @SystemApi
        public Builder setBroadcastName(String broadcastName) {
            if (broadcastName != null && (broadcastName.length() > 32 || broadcastName.length() < 4)) {
                throw new IllegalArgumentException("Invalid broadcast name length");
            }
            this.mBroadcastName = broadcastName;
            return this;
        }

        @SystemApi
        public Builder setBroadcastCode(byte[] broadcastCode) {
            if (broadcastCode != null && (broadcastCode.length > 16 || broadcastCode.length < 4)) {
                throw new IllegalArgumentException("Invalid broadcast code length");
            }
            this.mBroadcastCode = broadcastCode;
            return this;
        }

        @SystemApi
        public Builder setPublicBroadcastMetadata(BluetoothLeAudioContentMetadata publicBroadcastMetadata) {
            this.mPublicBroadcastMetadata = publicBroadcastMetadata;
            return this;
        }

        @SystemApi
        public Builder addSubgroupSettings(BluetoothLeBroadcastSubgroupSettings subgroupSettings) {
            Objects.requireNonNull(subgroupSettings, "subgroupSettings cannot be null");
            this.mSubgroupSettings.add(subgroupSettings);
            return this;
        }

        @SystemApi
        public Builder clearSubgroupSettings() {
            this.mSubgroupSettings.clear();
            return this;
        }

        @SystemApi
        public BluetoothLeBroadcastSettings build() {
            if (this.mSubgroupSettings.isEmpty()) {
                throw new IllegalArgumentException("Must contain at least one subgroup");
            }
            return new BluetoothLeBroadcastSettings(this.mIsPublicBroadcast, this.mBroadcastName, this.mBroadcastCode, this.mPublicBroadcastMetadata, this.mSubgroupSettings);
        }
    }
}
