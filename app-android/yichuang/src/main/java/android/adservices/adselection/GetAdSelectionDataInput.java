package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdSelectionDataInput implements Parcelable {
    public static final Parcelable.Creator<GetAdSelectionDataInput> CREATOR = new Parcelable.Creator<GetAdSelectionDataInput>() { // from class: android.adservices.adselection.GetAdSelectionDataInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdSelectionDataInput createFromParcel(Parcel in) {
            return new GetAdSelectionDataInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdSelectionDataInput[] newArray(int size) {
            return new GetAdSelectionDataInput[size];
        }
    };
    private final String mCallerPackageName;
    private final Uri mCoordinatorOriginUri;
    private final AdTechIdentifier mSeller;
    private final SellerConfiguration mSellerConfiguration;

    private GetAdSelectionDataInput(AdTechIdentifier seller, String callerPackageName, Uri coordinatorOriginUri, SellerConfiguration sellerConfiguration) {
        Objects.requireNonNull(callerPackageName);
        this.mSeller = seller;
        this.mCallerPackageName = callerPackageName;
        this.mCoordinatorOriginUri = coordinatorOriginUri;
        this.mSellerConfiguration = sellerConfiguration;
    }

    private GetAdSelectionDataInput(Parcel in) {
        Objects.requireNonNull(in);
        Parcelable.Creator<AdTechIdentifier> creator = AdTechIdentifier.CREATOR;
        Objects.requireNonNull(creator);
        this.mSeller = (AdTechIdentifier) AdServicesParcelableUtil.readNullableFromParcel(in, new GetAdSelectionDataInput$$ExternalSyntheticLambda0(creator));
        this.mCallerPackageName = in.readString();
        final Parcelable.Creator creator2 = Uri.CREATOR;
        Objects.requireNonNull(creator2);
        this.mCoordinatorOriginUri = (Uri) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.adselection.GetAdSelectionDataInput$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (Uri) creator2.createFromParcel(parcel);
            }
        });
        final Parcelable.Creator<SellerConfiguration> creator3 = SellerConfiguration.CREATOR;
        Objects.requireNonNull(creator3);
        this.mSellerConfiguration = (SellerConfiguration) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.adselection.GetAdSelectionDataInput$$ExternalSyntheticLambda2
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (SellerConfiguration) creator3.createFromParcel(parcel);
            }
        });
    }

    public boolean equals(Object o) {
        if (!(o instanceof GetAdSelectionDataInput)) {
            return false;
        }
        GetAdSelectionDataInput obj = (GetAdSelectionDataInput) o;
        return Objects.equals(this.mSeller, obj.mSeller) && Objects.equals(this.mCallerPackageName, obj.mCallerPackageName) && Objects.equals(this.mCoordinatorOriginUri, obj.mCoordinatorOriginUri) && Objects.equals(this.mSellerConfiguration, obj.mSellerConfiguration);
    }

    public int hashCode() {
        return Objects.hash(this.mSeller, this.mCallerPackageName, this.mCoordinatorOriginUri, this.mSellerConfiguration);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mSeller, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.GetAdSelectionDataInput$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AdTechIdentifier) obj).writeToParcel(parcel, flags);
            }
        });
        dest.writeString(this.mCallerPackageName);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mCoordinatorOriginUri, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.GetAdSelectionDataInput$$ExternalSyntheticLambda4
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((Uri) obj).writeToParcel(parcel, flags);
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mSellerConfiguration, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.GetAdSelectionDataInput$$ExternalSyntheticLambda5
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((SellerConfiguration) obj).writeToParcel(parcel, flags);
            }
        });
    }

    public AdTechIdentifier getSeller() {
        return this.mSeller;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    public Uri getCoordinatorOriginUri() {
        return this.mCoordinatorOriginUri;
    }

    public SellerConfiguration getSellerConfiguration() {
        return this.mSellerConfiguration;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mCallerPackageName;
        private Uri mCoordinatorOrigin;
        private AdTechIdentifier mSeller;
        private SellerConfiguration mSellerConfiguration;

        public Builder setSeller(AdTechIdentifier seller) {
            this.mSeller = seller;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public Builder setCoordinatorOriginUri(Uri coordinatorOrigin) {
            this.mCoordinatorOrigin = coordinatorOrigin;
            return this;
        }

        public Builder setSellerConfiguration(SellerConfiguration sellerConfiguration) {
            this.mSellerConfiguration = sellerConfiguration;
            return this;
        }

        public GetAdSelectionDataInput build() {
            Objects.requireNonNull(this.mCallerPackageName);
            return new GetAdSelectionDataInput(this.mSeller, this.mCallerPackageName, this.mCoordinatorOrigin, this.mSellerConfiguration);
        }
    }
}
