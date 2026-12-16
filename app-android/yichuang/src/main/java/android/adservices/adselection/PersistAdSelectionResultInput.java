package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import com.android.internal.util.Preconditions;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class PersistAdSelectionResultInput implements Parcelable {
    public static final Parcelable.Creator<PersistAdSelectionResultInput> CREATOR = new Parcelable.Creator<PersistAdSelectionResultInput>() { // from class: android.adservices.adselection.PersistAdSelectionResultInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PersistAdSelectionResultInput createFromParcel(Parcel in) {
            return new PersistAdSelectionResultInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PersistAdSelectionResultInput[] newArray(int size) {
            return new PersistAdSelectionResultInput[size];
        }
    };
    private final long mAdSelectionId;
    private final byte[] mAdSelectionResult;
    private final String mCallerPackageName;
    private final AdTechIdentifier mSeller;

    private PersistAdSelectionResultInput(long adSelectionId, AdTechIdentifier seller, byte[] adSelectionResult, String callerPackageName) {
        Objects.requireNonNull(callerPackageName);
        this.mAdSelectionId = adSelectionId;
        this.mSeller = seller;
        this.mAdSelectionResult = adSelectionResult;
        this.mCallerPackageName = callerPackageName;
    }

    private PersistAdSelectionResultInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionId = in.readLong();
        Parcelable.Creator<AdTechIdentifier> creator = AdTechIdentifier.CREATOR;
        Objects.requireNonNull(creator);
        this.mSeller = (AdTechIdentifier) AdServicesParcelableUtil.readNullableFromParcel(in, new GetAdSelectionDataInput$$ExternalSyntheticLambda0(creator));
        this.mAdSelectionResult = in.createByteArray();
        this.mCallerPackageName = in.readString();
    }

    public boolean equals(Object o) {
        if (!(o instanceof PersistAdSelectionResultInput)) {
            return false;
        }
        PersistAdSelectionResultInput obj = (PersistAdSelectionResultInput) o;
        return this.mAdSelectionId == obj.mAdSelectionId && Objects.equals(this.mSeller, obj.mSeller) && Arrays.equals(this.mAdSelectionResult, obj.mAdSelectionResult) && Objects.equals(this.mCallerPackageName, obj.mCallerPackageName);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), this.mSeller, Integer.valueOf(Arrays.hashCode(this.mAdSelectionResult)), this.mCallerPackageName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        dest.writeLong(this.mAdSelectionId);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mSeller, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.PersistAdSelectionResultInput$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AdTechIdentifier) obj).writeToParcel(parcel, flags);
            }
        });
        dest.writeByteArray(this.mAdSelectionResult);
        dest.writeString(this.mCallerPackageName);
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public AdTechIdentifier getSeller() {
        return this.mSeller;
    }

    public byte[] getAdSelectionResult() {
        if (Objects.isNull(this.mAdSelectionResult)) {
            return null;
        }
        return Arrays.copyOf(this.mAdSelectionResult, this.mAdSelectionResult.length);
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mAdSelectionId;
        private byte[] mAdSelectionResult;
        private String mCallerPackageName;
        private AdTechIdentifier mSeller;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setSeller(AdTechIdentifier seller) {
            this.mSeller = seller;
            return this;
        }

        public Builder setAdSelectionResult(byte[] adSelectionResult) {
            if (!Objects.isNull(adSelectionResult)) {
                this.mAdSelectionResult = Arrays.copyOf(adSelectionResult, adSelectionResult.length);
            } else {
                this.mAdSelectionResult = null;
            }
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public PersistAdSelectionResultInput build() {
            Objects.requireNonNull(this.mCallerPackageName);
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new PersistAdSelectionResultInput(this.mAdSelectionId, this.mSeller, this.mAdSelectionResult, this.mCallerPackageName);
        }
    }
}
