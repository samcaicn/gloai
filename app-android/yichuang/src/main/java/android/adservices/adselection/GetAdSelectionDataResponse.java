package android.adservices.adselection;

import android.content.res.AssetFileDescriptor;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import com.android.internal.util.Preconditions;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdSelectionDataResponse implements Parcelable {
    public static final Parcelable.Creator<GetAdSelectionDataResponse> CREATOR = new Parcelable.Creator<GetAdSelectionDataResponse>() { // from class: android.adservices.adselection.GetAdSelectionDataResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdSelectionDataResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new GetAdSelectionDataResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdSelectionDataResponse[] newArray(int size) {
            return new GetAdSelectionDataResponse[size];
        }
    };
    private final byte[] mAdSelectionData;
    private final long mAdSelectionId;
    private final AssetFileDescriptor mAssetFileDescriptor;

    private GetAdSelectionDataResponse(long adSelectionId, byte[] adSelectionData, AssetFileDescriptor assetFileDescriptor) {
        this.mAdSelectionId = adSelectionId;
        this.mAdSelectionData = adSelectionData;
        this.mAssetFileDescriptor = assetFileDescriptor;
    }

    private GetAdSelectionDataResponse(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionId = in.readLong();
        this.mAdSelectionData = in.createByteArray();
        final Parcelable.Creator creator = AssetFileDescriptor.CREATOR;
        Objects.requireNonNull(creator);
        this.mAssetFileDescriptor = (AssetFileDescriptor) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.adselection.GetAdSelectionDataResponse$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (AssetFileDescriptor) creator.createFromParcel(parcel);
            }
        });
    }

    public boolean equals(Object o) {
        if (!(o instanceof GetAdSelectionDataResponse)) {
            return false;
        }
        GetAdSelectionDataResponse response = (GetAdSelectionDataResponse) o;
        return this.mAdSelectionId == response.mAdSelectionId && Arrays.equals(this.mAdSelectionData, response.mAdSelectionData) && Objects.equals(this.mAssetFileDescriptor, response.mAssetFileDescriptor);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), Integer.valueOf(Arrays.hashCode(this.mAdSelectionData)), this.mAssetFileDescriptor);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public byte[] getAdSelectionData() {
        if (Objects.isNull(this.mAdSelectionData)) {
            return null;
        }
        return Arrays.copyOf(this.mAdSelectionData, this.mAdSelectionData.length);
    }

    public AssetFileDescriptor getAssetFileDescriptor() {
        return this.mAssetFileDescriptor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        dest.writeLong(this.mAdSelectionId);
        dest.writeByteArray(this.mAdSelectionData);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mAssetFileDescriptor, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.GetAdSelectionDataResponse$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AssetFileDescriptor) obj).writeToParcel(parcel, flags);
            }
        });
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private byte[] mAdSelectionData;
        private long mAdSelectionId;
        private AssetFileDescriptor mAssetFileDescriptor;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdSelectionData(byte[] adSelectionData) {
            if (!Objects.isNull(adSelectionData)) {
                this.mAdSelectionData = Arrays.copyOf(adSelectionData, adSelectionData.length);
            } else {
                this.mAdSelectionData = null;
            }
            return this;
        }

        public Builder setAssetFileDescriptor(AssetFileDescriptor assetFileDescriptor) {
            this.mAssetFileDescriptor = assetFileDescriptor;
            return this;
        }

        public GetAdSelectionDataResponse build() {
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new GetAdSelectionDataResponse(this.mAdSelectionId, this.mAdSelectionData, this.mAssetFileDescriptor);
        }
    }
}
