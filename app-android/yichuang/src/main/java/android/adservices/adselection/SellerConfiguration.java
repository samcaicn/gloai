package android.adservices.adselection;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import com.android.internal.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class SellerConfiguration implements Parcelable {
    public static final Parcelable.Creator<SellerConfiguration> CREATOR = new Parcelable.Creator<SellerConfiguration>() { // from class: android.adservices.adselection.SellerConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SellerConfiguration createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new SellerConfiguration(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SellerConfiguration[] newArray(int size) {
            return new SellerConfiguration[size];
        }
    };
    private final int mMaximumPayloadSizeBytes;
    private final Set<PerBuyerConfiguration> mPerBuyerConfigurations;

    private SellerConfiguration(final Parcel in) {
        this.mMaximumPayloadSizeBytes = in.readInt();
        List<PerBuyerConfiguration> perBuyerConfigurationList = (List) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.adselection.SellerConfiguration$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                ArrayList createTypedArrayList;
                createTypedArrayList = in.createTypedArrayList(PerBuyerConfiguration.CREATOR);
                return createTypedArrayList;
            }
        });
        if (Objects.nonNull(perBuyerConfigurationList)) {
            this.mPerBuyerConfigurations = new HashSet(perBuyerConfigurationList);
        } else {
            this.mPerBuyerConfigurations = new HashSet();
        }
    }

    private SellerConfiguration(int maximumPayloadSizeBytes, Set<PerBuyerConfiguration> perBuyerConfigurations) {
        this.mMaximumPayloadSizeBytes = maximumPayloadSizeBytes;
        this.mPerBuyerConfigurations = perBuyerConfigurations;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(final Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mMaximumPayloadSizeBytes);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mPerBuyerConfigurations, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.SellerConfiguration$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                dest.writeTypedList(new ArrayList((Set) obj));
            }
        });
    }

    public boolean equals(Object o) {
        if (!(o instanceof SellerConfiguration)) {
            return false;
        }
        SellerConfiguration sellerConfiguration = (SellerConfiguration) o;
        return Objects.equals(Integer.valueOf(this.mMaximumPayloadSizeBytes), Integer.valueOf(sellerConfiguration.mMaximumPayloadSizeBytes)) && Objects.equals(this.mPerBuyerConfigurations, sellerConfiguration.mPerBuyerConfigurations);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mMaximumPayloadSizeBytes), this.mPerBuyerConfigurations);
    }

    public int getMaximumPayloadSizeBytes() {
        return this.mMaximumPayloadSizeBytes;
    }

    public Set<PerBuyerConfiguration> getPerBuyerConfigurations() {
        return this.mPerBuyerConfigurations;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mMaximumPayloadSizeBytes;
        private Set<PerBuyerConfiguration> mPerBuyerConfigurations = new HashSet();

        public Builder setMaximumPayloadSizeBytes(int maximumPayloadSizeBytes) {
            this.mMaximumPayloadSizeBytes = maximumPayloadSizeBytes;
            Preconditions.checkArgument(maximumPayloadSizeBytes > 0, "Maximum payload of size %d must be greater than 0.", new Object[]{Integer.valueOf(maximumPayloadSizeBytes)});
            return this;
        }

        public Builder setPerBuyerConfigurations(Set<PerBuyerConfiguration> perBuyerConfigurations) {
            this.mPerBuyerConfigurations = (Set) Objects.requireNonNull(perBuyerConfigurations, "Per Buyer Configurations cannot be null.");
            return this;
        }

        public SellerConfiguration build() {
            if (this.mMaximumPayloadSizeBytes == 0) {
                throw new IllegalStateException("Maximum size must be set.");
            }
            return new SellerConfiguration(this.mMaximumPayloadSizeBytes, this.mPerBuyerConfigurations);
        }
    }
}
