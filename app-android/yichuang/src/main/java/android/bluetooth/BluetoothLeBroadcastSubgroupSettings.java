package android.bluetooth;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeBroadcastSubgroupSettings implements Parcelable {

    @SystemApi
    public static final Parcelable.Creator<BluetoothLeBroadcastSubgroupSettings> CREATOR = new Parcelable.Creator<BluetoothLeBroadcastSubgroupSettings>() { // from class: android.bluetooth.BluetoothLeBroadcastSubgroupSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothLeBroadcastSubgroupSettings createFromParcel(Parcel in) {
            Builder builder = new Builder();
            builder.setPreferredQuality(in.readInt());
            builder.setContentMetadata((BluetoothLeAudioContentMetadata) in.readTypedObject(BluetoothLeAudioContentMetadata.CREATOR));
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothLeBroadcastSubgroupSettings[] newArray(int size) {
            return new BluetoothLeBroadcastSubgroupSettings[size];
        }
    };

    @SystemApi
    public static final int QUALITY_HIGH = 1;

    @SystemApi
    public static final int QUALITY_STANDARD = 0;
    private final BluetoothLeAudioContentMetadata mContentMetadata;
    private final int mPreferredQuality;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface Quality {
    }

    private BluetoothLeBroadcastSubgroupSettings(int preferredQuality, BluetoothLeAudioContentMetadata contentMetadata) {
        this.mPreferredQuality = preferredQuality;
        this.mContentMetadata = contentMetadata;
    }

    public boolean equals(Object o) {
        if (!(o instanceof BluetoothLeBroadcastSubgroupSettings)) {
            return false;
        }
        BluetoothLeBroadcastSubgroupSettings other = (BluetoothLeBroadcastSubgroupSettings) o;
        return this.mPreferredQuality == other.getPreferredQuality() && this.mContentMetadata.equals(other.getContentMetadata());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mPreferredQuality), this.mContentMetadata);
    }

    @SystemApi
    public BluetoothLeAudioContentMetadata getContentMetadata() {
        return this.mContentMetadata;
    }

    @SystemApi
    public int getPreferredQuality() {
        return this.mPreferredQuality;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mPreferredQuality);
        out.writeTypedObject(this.mContentMetadata, 0);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private BluetoothLeAudioContentMetadata mContentMetadata;
        private int mPreferredQuality;

        @SystemApi
        public Builder() {
            this.mContentMetadata = null;
            this.mPreferredQuality = 0;
        }

        @SystemApi
        public Builder(BluetoothLeBroadcastSubgroupSettings original) {
            this.mContentMetadata = null;
            this.mPreferredQuality = 0;
            this.mPreferredQuality = original.getPreferredQuality();
            this.mContentMetadata = original.getContentMetadata();
        }

        @SystemApi
        public Builder setPreferredQuality(int preferredQuality) {
            this.mPreferredQuality = preferredQuality;
            return this;
        }

        @SystemApi
        public Builder setContentMetadata(BluetoothLeAudioContentMetadata contentMetadata) {
            Objects.requireNonNull(contentMetadata, "contentMetadata cannot be null");
            this.mContentMetadata = contentMetadata;
            return this;
        }

        @SystemApi
        public BluetoothLeBroadcastSubgroupSettings build() {
            Objects.requireNonNull(this.mContentMetadata, "ContentMetadata is null");
            if (this.mPreferredQuality != 0 && this.mPreferredQuality != 1) {
                throw new IllegalArgumentException("Must set audio quality to either Standard or High");
            }
            return new BluetoothLeBroadcastSubgroupSettings(this.mPreferredQuality, this.mContentMetadata);
        }
    }
}
