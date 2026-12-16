package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class UpdateAdCounterHistogramInput implements Parcelable {
    public static final Parcelable.Creator<UpdateAdCounterHistogramInput> CREATOR = new Parcelable.Creator<UpdateAdCounterHistogramInput>() { // from class: android.adservices.adselection.UpdateAdCounterHistogramInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpdateAdCounterHistogramInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new UpdateAdCounterHistogramInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpdateAdCounterHistogramInput[] newArray(int size) {
            return new UpdateAdCounterHistogramInput[size];
        }
    };
    private static final String UNSET_CALLER_PACKAGE_NAME_MESSAGE = "Caller package name must not be null";
    private final int mAdEventType;
    private final long mAdSelectionId;
    private final AdTechIdentifier mCallerAdTech;
    private final String mCallerPackageName;

    private UpdateAdCounterHistogramInput(Builder builder) {
        Objects.requireNonNull(builder);
        this.mAdSelectionId = builder.mAdSelectionId;
        this.mAdEventType = builder.mAdEventType;
        this.mCallerAdTech = builder.mCallerAdTech;
        this.mCallerPackageName = builder.mCallerPackageName;
    }

    private UpdateAdCounterHistogramInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionId = in.readLong();
        this.mAdEventType = in.readInt();
        this.mCallerAdTech = AdTechIdentifier.CREATOR.createFromParcel(in);
        this.mCallerPackageName = in.readString();
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public int getAdEventType() {
        return this.mAdEventType;
    }

    public AdTechIdentifier getCallerAdTech() {
        return this.mCallerAdTech;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mAdSelectionId);
        dest.writeInt(this.mAdEventType);
        this.mCallerAdTech.writeToParcel(dest, flags);
        dest.writeString(this.mCallerPackageName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateAdCounterHistogramInput)) {
            return false;
        }
        UpdateAdCounterHistogramInput that = (UpdateAdCounterHistogramInput) o;
        return this.mAdSelectionId == that.mAdSelectionId && this.mAdEventType == that.mAdEventType && this.mCallerAdTech.equals(that.mCallerAdTech) && this.mCallerPackageName.equals(that.mCallerPackageName);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), Integer.valueOf(this.mAdEventType), this.mCallerAdTech, this.mCallerPackageName);
    }

    public String toString() {
        return "UpdateAdCounterHistogramInput{mAdSelectionId=" + this.mAdSelectionId + ", mAdEventType=" + this.mAdEventType + ", mCallerAdTech=" + this.mCallerAdTech + ", mCallerPackageName='" + this.mCallerPackageName + "'}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mAdEventType;
        private long mAdSelectionId;
        private AdTechIdentifier mCallerAdTech;
        private String mCallerPackageName;

        public Builder(long adSelectionId, int adEventType, AdTechIdentifier callerAdTech, String callerPackageName) {
            Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            Preconditions.checkArgument(adEventType != 0, UpdateAdCounterHistogramRequest.DISALLOW_AD_EVENT_TYPE_WIN_MESSAGE);
            Preconditions.checkArgument(adEventType >= 0 && adEventType <= 3, UpdateAdCounterHistogramRequest.INVALID_AD_EVENT_TYPE_MESSAGE);
            Objects.requireNonNull(callerAdTech, UpdateAdCounterHistogramRequest.UNSET_CALLER_ADTECH_MESSAGE);
            Objects.requireNonNull(callerPackageName, UpdateAdCounterHistogramInput.UNSET_CALLER_PACKAGE_NAME_MESSAGE);
            this.mAdSelectionId = adSelectionId;
            this.mAdEventType = adEventType;
            this.mCallerAdTech = callerAdTech;
            this.mCallerPackageName = callerPackageName;
        }

        public Builder setAdSelectionId(long adSelectionId) {
            Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdEventType(int adEventType) {
            Preconditions.checkArgument(adEventType != 0, UpdateAdCounterHistogramRequest.DISALLOW_AD_EVENT_TYPE_WIN_MESSAGE);
            Preconditions.checkArgument(adEventType >= 0 && adEventType <= 3, UpdateAdCounterHistogramRequest.INVALID_AD_EVENT_TYPE_MESSAGE);
            this.mAdEventType = adEventType;
            return this;
        }

        public Builder setCallerAdTech(AdTechIdentifier callerAdTech) {
            Objects.requireNonNull(callerAdTech, UpdateAdCounterHistogramRequest.UNSET_CALLER_ADTECH_MESSAGE);
            this.mCallerAdTech = callerAdTech;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName, UpdateAdCounterHistogramInput.UNSET_CALLER_PACKAGE_NAME_MESSAGE);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public UpdateAdCounterHistogramInput build() {
            return new UpdateAdCounterHistogramInput(this);
        }
    }
}
