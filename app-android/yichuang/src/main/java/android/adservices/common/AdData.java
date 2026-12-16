package android.adservices.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import com.android.internal.util.Preconditions;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdData implements Parcelable {
    public static final Parcelable.Creator<AdData> CREATOR = new Parcelable.Creator<AdData>() { // from class: android.adservices.common.AdData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdData createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdData(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdData[] newArray(int size) {
            return new AdData[size];
        }
    };
    public static final int MAX_NUM_AD_COUNTER_KEYS = 10;
    public static final String NUM_AD_COUNTER_KEYS_EXCEEDED_FORMAT = "AdData should have no more than %d ad counter keys";
    private final Set<Integer> mAdCounterKeys;
    private final AdFilters mAdFilters;
    private final String mAdRenderId;
    private final String mMetadata;
    private final Uri mRenderUri;

    private AdData(Builder builder) {
        Objects.requireNonNull(builder);
        this.mRenderUri = builder.mRenderUri;
        this.mMetadata = builder.mMetadata;
        this.mAdCounterKeys = builder.mAdCounterKeys;
        this.mAdFilters = builder.mAdFilters;
        this.mAdRenderId = builder.mAdRenderId;
    }

    private AdData(Parcel in) {
        Objects.requireNonNull(in);
        this.mRenderUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mMetadata = in.readString();
        this.mAdCounterKeys = (Set) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.common.AdData$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return AdServicesParcelableUtil.readIntegerSetFromParcel(parcel);
            }
        });
        final Parcelable.Creator<AdFilters> creator = AdFilters.CREATOR;
        Objects.requireNonNull(creator);
        this.mAdFilters = (AdFilters) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.common.AdData$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (AdFilters) creator.createFromParcel(parcel);
            }
        });
        this.mAdRenderId = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        this.mRenderUri.writeToParcel(dest, flags);
        dest.writeString(this.mMetadata);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mAdCounterKeys, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.common.AdData$$ExternalSyntheticLambda2
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                AdServicesParcelableUtil.writeIntegerSetToParcel(parcel, (Set) obj);
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mAdFilters, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.common.AdData$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AdFilters) obj).writeToParcel(parcel, flags);
            }
        });
        dest.writeString(this.mAdRenderId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Uri getRenderUri() {
        return this.mRenderUri;
    }

    public String getMetadata() {
        return this.mMetadata;
    }

    public Set<Integer> getAdCounterKeys() {
        return this.mAdCounterKeys;
    }

    public AdFilters getAdFilters() {
        return this.mAdFilters;
    }

    public String getAdRenderId() {
        return this.mAdRenderId;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdData)) {
            return false;
        }
        AdData adData = (AdData) o;
        return this.mRenderUri.equals(adData.mRenderUri) && this.mMetadata.equals(adData.mMetadata) && this.mAdCounterKeys.equals(adData.mAdCounterKeys) && Objects.equals(this.mAdFilters, adData.mAdFilters) && Objects.equals(this.mAdRenderId, adData.mAdRenderId);
    }

    public int hashCode() {
        return Objects.hash(this.mRenderUri, this.mMetadata, this.mAdCounterKeys, this.mAdFilters);
    }

    public String toString() {
        return "AdData{mRenderUri=" + this.mRenderUri + ", mMetadata='" + this.mMetadata + "', mAdCounterKeys=" + this.mAdCounterKeys + ", mAdFilters=" + this.mAdFilters + ", mAdRenderId='" + this.mAdRenderId + "'}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Set<Integer> mAdCounterKeys = new HashSet();
        private AdFilters mAdFilters;
        private String mAdRenderId;
        private String mMetadata;
        private Uri mRenderUri;

        public Builder setRenderUri(Uri renderUri) {
            Objects.requireNonNull(renderUri);
            this.mRenderUri = renderUri;
            return this;
        }

        public Builder setMetadata(String metadata) {
            Objects.requireNonNull(metadata);
            this.mMetadata = metadata;
            return this;
        }

        public Builder setAdCounterKeys(Set<Integer> adCounterKeys) {
            Objects.requireNonNull(adCounterKeys);
            Preconditions.checkArgument(!adCounterKeys.contains(null), "Ad counter keys must not contain null value");
            Preconditions.checkArgument(adCounterKeys.size() <= 10, AdData.NUM_AD_COUNTER_KEYS_EXCEEDED_FORMAT, new Object[]{10});
            this.mAdCounterKeys = adCounterKeys;
            return this;
        }

        public Builder setAdFilters(AdFilters adFilters) {
            this.mAdFilters = adFilters;
            return this;
        }

        public Builder setAdRenderId(String adRenderId) {
            this.mAdRenderId = adRenderId;
            return this;
        }

        public AdData build() {
            Objects.requireNonNull(this.mRenderUri, "The render URI has not been provided");
            Objects.requireNonNull(this.mMetadata, "The metadata has not been provided");
            return new AdData(this);
        }
    }
}
